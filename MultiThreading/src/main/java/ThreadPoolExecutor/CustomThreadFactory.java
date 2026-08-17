package ThreadPoolExecutor;

import java.util.concurrent.ThreadFactory;

public class CustomThreadFactory implements ThreadFactory {

        @Override
        public Thread newThread(Runnable r) {
            //Runnable data type is used for an object containing a specific block of logic that can be executed.
            Thread t= new Thread(r);
            t.setDaemon(false);
            t.setPriority(Thread.NORM_PRIORITY);
            return t;
        }
}
