package com.example.surveillance.entity;

import com.google.gson.annotations.SerializedName;

import java.util.List;

public class ApiResponse<T> {
    @SerializedName("code")
    private int code;

    @SerializedName("message")
    private String message;

    @SerializedName("data")
    private T data;

    public int getCode() { return code; }
    public String getMessage() { return message; }
    public T getData() { return data; }
    public boolean isSuccess() { return code == 200; }

    public static class PageInfo<T> {
        @SerializedName("total")
        private int total;

        @SerializedName("page")
        private int page;

        @SerializedName("size")
        private int size;

        @SerializedName("list")
        private List<T> list;

        public int getTotal() { return total; }
        public int getPage() { return page; }
        public int getSize() { return size; }
        public List<T> getList() { return list; }
    }
}
