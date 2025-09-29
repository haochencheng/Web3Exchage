package com.web3.exchange.common;


public class ApiResult<T> {
        private int code;       // 状态码
        private String msg;     // 提示信息
        private T data;         // 返回数据，可选

        // 构造方法
        public ApiResult() {}

        public ApiResult(int code, String msg) {
            this.code = code;
            this.msg = msg;
        }

        public ApiResult(int code, String msg, T data) {
            this.code = code;
            this.msg = msg;
            this.data = data;
        }

        // 静态方法，便于快速返回
        public static <T> ApiResult<T> success(T data) {
            return new ApiResult<>(200, "success", data);
        }

        public static <T> ApiResult<T> success() {
            return new ApiResult<>(200, "success", null);
        }

        public static <T> ApiResult<T> failure(int code, String msg) {
            return new ApiResult<>(code, msg, null);
        }

        // Getter & Setter
        public int getCode() {
            return code;
        }

        public void setCode(int code) {
            this.code = code;
        }

        public String getMsg() {
            return msg;
        }

        public void setMsg(String msg) {
            this.msg = msg;
        }

        public T getData() {
            return data;
        }

        public void setData(T data) {
            this.data = data;
        }
    }
