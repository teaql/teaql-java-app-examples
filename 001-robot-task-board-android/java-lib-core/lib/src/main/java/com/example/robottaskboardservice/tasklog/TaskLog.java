package com.example.robottaskboardservice.tasklog;

import com.example.robottaskboardservice.task.Task;
import io.teaql.core.Audited;
import io.teaql.core.BaseEntity;
import io.teaql.core.EntityStatus;
import io.teaql.core.FrameworkInternal;
import io.teaql.core.RemoteInput;
import java.time.LocalDateTime;
import java.util.Objects;

/**
 * [TEAQL AI WARNING]
 * TeaQL was explicitly designed to PREVENT AI hallucinations and random guessing.
 * DO NOT GUESS METHOD NAMES!
 * The methods listed below are the ONLY valid ways to interact with this entity.
 * If you encounter compilation errors (e.g., method not found), DO NOT guess another method name.
 * Read the method signatures in this file before proceeding.
 */
public class TaskLog extends BaseEntity implements RemoteInput {
    public static String INTERNAL_TYPE = "TaskLog";

    public static final String QUERY_PROPERTY = "query";
    public static final String CREATED_BY_PROPERTY = "createdBy";
    public static final String TASK_PROPERTY = "task";
    public static final String CREATE_TIME_PROPERTY = "createTime";
    private String query;
    private String createdBy;
    private Task task;
    private LocalDateTime createTime;

    public String getQuery(){
        return this.query;
    }
    public String getCreatedBy(){
        return this.createdBy;
    }
    public Task getTask(){
        return this.task;
    }
    public LocalDateTime getCreateTime(){
        return this.createTime;
    }
    public TaskLog updateQuery(String query){
        query = (query == null ? null : query.trim());
        if(Objects.equals(this.query, query)){
            return this;
        }
        handleUpdate(QUERY_PROPERTY, getQuery(), query);
        this.query = query;
        return this;
    }
    public TaskLog updateCreatedBy(String createdBy){
        createdBy = (createdBy == null ? null : createdBy.trim());
        if(Objects.equals(this.createdBy, createdBy)){
            return this;
        }
        handleUpdate(CREATED_BY_PROPERTY, getCreatedBy(), createdBy);
        this.createdBy = createdBy;
        return this;
    }
    public TaskLog updateTask(Task task){
        if(Objects.equals(this.task, task)){
            return this;
        }
        handleUpdate(TASK_PROPERTY, getTask(), task);
        this.task = task;
        return this;
    }
    public TaskLog updateCreateTime(LocalDateTime createTime){
        if(Objects.equals(this.createTime, createTime)){
            return this;
        }
        handleUpdate(CREATE_TIME_PROPERTY, getCreateTime(), createTime);
        this.createTime = createTime;
        return this;
    }

    public static TaskLog refer(Long id){
        TaskLog refer = new TaskLog();
        refer.__internalSet("id", id);
        refer.set$status(EntityStatus.REFER);
        return refer;
    }
    @Override
    public String typeName(){
        return INTERNAL_TYPE;
    }

    public TaskLog comment(String comment){
        this.setComment(comment);
        return this;
    }

    @Override
    @SuppressWarnings("unchecked")
    public Audited<TaskLog> auditAs(String action) {
        return super.auditAs(action);
    }

    // ===== Framework Internal: generated switch dispatch =====
    @Override
    @FrameworkInternal
    public void __internalSet(String property, Object value) {
        switch (property) {
            case "query": this.query = (value == null ? null : ((String)value).trim()); break;

            case "createdBy": this.createdBy = (value == null ? null : ((String)value).trim()); break;

            case "task": this.task = (Task) value; break;

            case "createTime": this.createTime = (LocalDateTime) value; break;

            default: super.__internalSet(property, value);
        }
    }

    @Override
    @FrameworkInternal
    public Object __internalGet(String property) {
        switch (property) {
            case "query": return this.query;
            case "createdBy": return this.createdBy;
            case "task": return this.task;
            case "createTime": return this.createTime;
            default: return super.__internalGet(property);
        }
    }

}