package com.er.orchestrator;

import com.er.core.domain.WorkItem;
import com.er.core.sevice.WorkItemService;


public class OrchestratorApplication {

    public static void main(String[] args) {
        final WorkItemService service = new WorkItemService();
        final WorkItem item = service.getWorkItem();

        System.out.println(item);
    }

}
