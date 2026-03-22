package com.hw.system.util.forkjoin;

import lombok.extern.slf4j.Slf4j;

import java.util.concurrent.ForkJoinPool;
import java.util.concurrent.ForkJoinWorkerThread;

/**
 * description:
 * author:dyx
 * date:2024/1/13 12:26
 **/
@Slf4j
public final class MyForkJoinPool {

    private static final int THREAD_NUMS = 4;

    private MyForkJoinPool() {
    }

    public static ForkJoinPool getInstance(String namePrefix) {
        MyForkJoinWorkerThreadFactory myForkJoinWorkerThreadFactory = new MyForkJoinWorkerThreadFactory(namePrefix);
        MyExceptionHandler handler = new MyExceptionHandler();
        return new ForkJoinPool(THREAD_NUMS, myForkJoinWorkerThreadFactory, handler, Boolean.TRUE);
    }

    static class MyExceptionHandler implements Thread.UncaughtExceptionHandler {
        @Override
        public void uncaughtException(Thread t, Throwable e) {
            log.error("Exception occurred in thread {}", t.getName());
            log.error("uncaughtException ---", e);
        }
    }

    static class MyForkJoinWorkerThreadFactory implements ForkJoinPool.ForkJoinWorkerThreadFactory {
        private String namePrefix;

        MyForkJoinWorkerThreadFactory(String namePrefix) {
            if (namePrefix == null) {
                throw new NullPointerException("MyForkJoinPool namePrefix is null");
            }
            this.namePrefix = namePrefix;
        }

        @Override
        public ForkJoinWorkerThread newThread(ForkJoinPool pool) {
            MyForkJoinWorkerThread thread = new MyForkJoinWorkerThread(pool);
            thread.setName(namePrefix + thread.getPoolIndex());
            return thread;
        }

        private static class MyForkJoinWorkerThread extends ForkJoinWorkerThread {
            protected MyForkJoinWorkerThread(ForkJoinPool pool) {
                super(pool);
            }
        }
    }
}
