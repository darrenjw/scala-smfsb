/*
Sim.scala

Simulation utilities

 */

package smfsb

import annotation.tailrec

/** Functions for simulating data associated with a Markov process given an
  * appropriate transition kernel.
  */
object Sim {

  /** Use a transition kernel to simulate states on a regular time grid
    *
    * @param x0
    *   Initial state
    * @param t0
    *   Initial time
    * @param tt
    *   The terminal time
    * @param dt
    *   The time step of the output time grid
    * @param stepFun
    *   The transition kernel, such as output by one of the functions in `Sim`
    *
    * @return
    *   A time series of simulated states corresponding to a single realisation
    *   of the underlying stochastic process
    */
  def ts[S](
      x0: S,
      t0: Time = 0.0,
      tt: Time = 100.0,
      dt: Time = 0.1,
      stepFun: (S, Time, Time) => S
  ): Ts[S] = {
    // compute the grid by multiplication to avoid accumulating rounding error
    val n = math.max(0, math.ceil((tt - t0) / dt - 1.0e-8).toInt)
    @tailrec
    def go(list: Ts[S], i: Int): Ts[S] =
      if (i >= n) list
      else {
        val (t, x) = list.head
        val t1 = t0 + (i + 1) * dt
        go((t1, stepFun(x, t, t1 - t)) :: list, i + 1)
      }
    go(List((t0, x0)), 0).reverse
  }

  /** Use a transition kernel to simulate states on an irregular time grid
    *
    * @param x0
    *   Initial state
    * @param t0
    *   Initial time
    * @param timeList
    *   A list of times where the state of the process is required
    * @param stepFun
    *   The transition kernel, such as output by one of the functions in `Sim`
    *
    * @return
    *   A time series of simulated states at the required times corresponding to
    *   a single realisation of the underlying stochastic process
    */
  // TODO: (2.0) drop the unused State bound (here and on sample)
  def times[S: State](
      x0: S,
      t0: Time = 0.0,
      timeList: List[Time],
      stepFun: (S, Time, Time) => S
  ): Ts[S] = {
    @tailrec
    def go(acc: Ts[S], t: Time, x: S, timeList: List[Time]): Ts[S] =
      timeList match {
        case Nil => acc.reverse
        case t1 :: ts =>
          val x1 = stepFun(x, t, t1 - t)
          go((t1, x1) :: acc, t1, x1, ts)
      }
    go(Nil, t0, x0, timeList)
  }

  /** Simulate multiple independent realisations from a transition kernel
    *
    * @param n
    *   The number of realisations required
    * @param x0
    *   The initial state
    * @param t0
    *   The intial time
    * @param deltat
    *   The time interval over which to simulate the process
    * @param stepFun
    *   The transition kernel to use
    *
    * @return
    *   A `List` of realisations of the kernel at time `t0+deltat`
    */
  def sample[S: State](
      n: Int = 100,
      x0: S,
      t0: Time = 0.0,
      deltat: Time,
      stepFun: (S, Time, Time) => S
  ): List[S] = {
    @tailrec
    def go(
        list: List[S],
        n: Int
    ): List[S] = {
      if (n <= 0) list
      else {
        val x1 = stepFun(x0, t0, deltat)
        go(x1 :: list, n - 1)
      }
    }
    go(Nil, n).reverse
  }

  /** A function for producing a very simple plot of a time series, useful for a
    * quick eye-balling of simulation output. Called purely for the side-effect
    * of rendering a plot on the console.
    *
    * @param ts
    *   A time series of `States`
    * @param title
    *   Optional figure title
    */
  def plotTs[S: State](ts: Ts[S], title: String = ""): Unit = {
    import breeze.plot._
    import breeze.linalg._
    val times = DenseVector((ts map (_._1)).toArray)
    val idx = 0 until ts(0)._2.toDvd.length
    val states = ts map (_._2)
    val f = title match {
      case ""  => Figure()
      case ttl => Figure(ttl)
    }
    val p = f.subplot(0)
    idx.foreach(i =>
      p += plot(times, DenseVector((states map (_.toDvd.apply(i))).toArray))
    )
    p.xlabel = "Time"
    p.ylabel = "Species count"
    f.saveas("TsPlot.png")
  }

  /** Utility for converting a time series to a CSV string
    *
    * @param ts
    *   A time series of `States`
    *
    * @return
    *   A CSV string
    */
  def toCsv[S: State](ts: Ts[S]): String = {
    val ls = ts map { t => t._1.toString + "," + t._2.toCsv + "\n" }
    ls.foldLeft("")(_ + _)
  }

}

// eof
