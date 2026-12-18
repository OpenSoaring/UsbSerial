package com.felhr.usbserial;

abstract class AbstractWorkerThread extends Thread {
    boolean firstTime = true;
    private volatile boolean keep = true;
    private volatile Thread workingThread;

    void stopThread() {
        keep = false;
        if (this.workingThread != null) {
            this.workingThread.interrupt();
        }
    }

    public final void run() {
        if (!this.keep) {
            return;
        }
        this.workingThread = Thread.currentThread();
        while (this.keep && (!this.workingThread.isInterrupted())) {
            doRun();
        }
    }

    /**
     * Is the thread still meant to run?  False once stopThread() was
     * called, for example while the device is being closed; an error of
     * the connection is then expected and not worth reporting.
     */
    boolean isRunning() {
        return keep;
    }

    abstract void doRun();
}
