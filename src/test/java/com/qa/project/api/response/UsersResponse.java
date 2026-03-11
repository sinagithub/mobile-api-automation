package com.qa.project.api.response;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.qa.project.api.models.User;
import java.util.List;

@JsonIgnoreProperties(ignoreUnknown = true)
public class UsersResponse {

    private List<User> users;
    private int total;
    private int limit;
    private int skip;

    public int getSkip() {
        return skip;
    }

    public void setSkip(int skip) {
        this.skip = skip;
    }

    public int getLimit() {
        return limit;
    }

    public void setLimit(int limit) {
        this.limit = limit;
    }

    public int getTotal() {
        return total;
    }

    public void setTotal(int total) {
        this.total = total;
    }

    public List<User> getUsers() {
        return users;
    }

    public void setUsers(List<User> users) {
        this.users = users;
    }

}
