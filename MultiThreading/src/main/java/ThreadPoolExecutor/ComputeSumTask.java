package ThreadPoolExecutor;

import java.util.concurrent.RecursiveTask;

public class ComputeSumTask extends RecursiveTask<Integer> {

    int start;
    int end;
    public ComputeSumTask(int start,int end) {
        this.start = start;
        this.end = end;
    }
    @Override
    protected Integer compute(){
        if(end-start>=3){
            int totalSum=0;
            for(int i=start;i<=end;i++){
                totalSum+=i;
            }
            return totalSum;
        }
        else{
            int mid=start + (end-start)/2;
            // split the task
            ComputeSumTask leftSubTask= new ComputeSumTask(start,mid);
            ComputeSumTask rightSubTask= new ComputeSumTask(mid+1,end);
            // fork subtasks for parallel execution
            leftSubTask.fork();
            rightSubTask.fork();
            // combine the results of subtasks
            int leftResult= leftSubTask.join();
            int rightResult = rightSubTask.join();

            return leftResult + rightResult;
        }
    }

}
