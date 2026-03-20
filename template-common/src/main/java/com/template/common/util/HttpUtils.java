package com.template.common.util;

import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import cn.hutool.http.*;
import com.template.common.constant.CommonConstant;
import com.template.common.exception.BusinessException;
import lombok.extern.slf4j.Slf4j;

import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.Map;
import java.util.function.Consumer;
import java.util.function.Supplier;

/**
 * @Description http请求工具类
 * @Author Bing
 * @Date 2024/10/18 11:30
 */
@Slf4j
public class HttpUtils {

    private final static HttpConfig DEFAULT_CONFIG = new HttpConfig();

    private HttpConfig httpConfig;

    private HttpUtils(HttpConfig httpConfig){
        this.httpConfig = httpConfig;
    }

    public static HttpUtils create(){
        return new HttpUtils(DEFAULT_CONFIG);
    }

    public static HttpUtils create(Supplier<HttpConfig> httpConfig){
        return new HttpUtils(httpConfig.get());
    }

    /**
     * delete请求
     * @param url
     * @param jsonParams
     * @param supplier
     * @return
     */
    public String delete(String url, String jsonParams,Consumer<HttpRequest> supplier){
        return getResult(url, jsonParams,httpConfig,httpRequest -> {
            httpRequest.header("Content-Type", ContentType.MULTIPART.getValue());
            httpRequest.setMethod(Method.DELETE);
            supplier.accept(httpRequest);
        });
    }

    /**
     * get请求
     * @param url
     * @param jsonParams
     * @return
     */
    public String get(String url, String jsonParams){
        return getResult(url, jsonParams,httpConfig,httpRequest -> {
            httpRequest.header("Content-Type", ContentType.MULTIPART.getValue());
            httpRequest.setMethod(Method.GET);
        });
    }

    /**
     * get请求
     * @param url
     * @param jsonParams
     * @return
     */
    public String get(String url, String jsonParams,Consumer<HttpRequest> supplier){
        return getResult(url, jsonParams,httpConfig,httpRequest -> {
            httpRequest.header("Content-Type", ContentType.MULTIPART.getValue());
            httpRequest.setMethod(Method.GET);
            supplier.accept(httpRequest);
        });
    }

    /**
     * postJson请求
     * @param url
     * @param jsonParams
     * @return
     */
    public String postJson(String url, String jsonParams){
        return postJson(url, jsonParams, httpConfig);
    }

    /**
     * postForm请求
     * @param url
     * @param jsonParams
     * @return
     */
    public String postForm(String url, String jsonParams){
        return postForm(url, jsonParams, httpConfig);
    }

    /**
     * postForm请求
     * @param url
     * @param jsonParams
     * @param httpConfig
     * @return
     */
    private String postForm(String url, String jsonParams, HttpConfig httpConfig){
        return getResult(url, jsonParams,httpConfig,httpRequest -> {
            httpRequest.header("Content-Type", ContentType.MULTIPART.getValue());
            httpRequest.setMethod(Method.POST);
        });
    }

    /**
     * 底层请求方法
     * @param url
     * @param jsonParams
     * @param httpConfig
     * @return
     */
    private String postJson(String url, String jsonParams, HttpConfig httpConfig){
        return getResult(url, jsonParams,httpConfig,httpRequest -> {
            httpRequest.header("Content-Type", ContentType.JSON.getValue());
            httpRequest.setMethod(Method.POST);
        });
    }

    /**
     * 封装请求参数
     * @param url
     * @param jsonParams
     * @param consumer
     * @return
     */
    private String getResult(String url, String jsonParams,HttpConfig httpConfig, Consumer<HttpRequest> consumer) {
        // 创建一个POST请求
        HttpResponse httpResult = null;
        try {
            HttpRequest httpRequest = HttpRequest.of(url);
            httpRequest.setConfig(httpConfig);
            if(ObjectUtil.isNotNull(consumer)){
                consumer.accept(httpRequest);
            }
            if(StrUtil.isBlank(jsonParams)){
                httpResult = httpRequest.execute();
            }else{
                httpResult = httpRequest.body(jsonParams).execute();
            }
            if (httpResult.getStatus() != 200) {
                return null;
            }
        } catch (Exception e) {
            log.error("请求失败", e);
        } finally {
            if (httpResult != null) {
                httpResult.close();
            }
        }
        String result = httpResult.body();
        log.info("======> HttpUtils 请求 url:{} | param:{} | 结果：{}",url,jsonParams,StrUtil.sub(result,0,5000));
        return result;
    }

    /**
     * 解析短链接
     * @param shortUrl
     * @return
     */
    public static String toParseRedirectUrl(String shortUrl){
        try {
            // 需要重定向的原始地址（示例短链接）
            URL url = new URL(shortUrl);
            HttpURLConnection connection = (HttpURLConnection) url.openConnection();
            setHeader(connection);
            connection.setInstanceFollowRedirects(false); // 禁用自动重定向

            // 获取响应码
            int responseCode = connection.getResponseCode();
            // 打印日志
            printLog(shortUrl,connection);
            // 处理301（永久重定向）和302（临时重定向）
            String redirectUrl = "";
            if (responseCode == HttpURLConnection.HTTP_MOVED_PERM
                    || responseCode == HttpURLConnection.HTTP_MOVED_TEMP) {

                // 从响应头获取重定向地址
                redirectUrl = connection.getHeaderField("Location");
            }
            connection.disconnect();
            return redirectUrl;
        } catch (IOException e) {
            BusinessException.throwBusException("解析短链接异常");
        }
        return "";
    }

    /**
     * 打印所有响应头
     * @param connection
     */
    private static void printLog(String shortUrl,HttpURLConnection connection){
        // 打印所有响应头（无论状态码是什么）
        StringBuilder sb = new StringBuilder("解析 ： "+shortUrl+" === 响应头 ===");
        sb.append(CommonConstant.LINE_END);
        for (Map.Entry<String, java.util.List<String>> entry : connection.getHeaderFields().entrySet()) {
            sb.append(entry.getKey() + ": " + entry.getValue()).append(CommonConstant.LINE_END);
        }
        log.info(sb.toString());
    }

    /**
     * 设置请求头信息
     * @param connection
     */
    private static void setHeader(HttpURLConnection connection){
        // 添加请求头信息
        connection.setRequestProperty("accept", "*/*");
        connection.setRequestProperty("accept-encoding", "gzip, deflate, br, zstd");
        connection.setRequestProperty("accept-language", "zh-CN,zh;q=0.9");
        connection.setRequestProperty("content-type", "application/json; charset=UTF-8");
        connection.setRequestProperty("priority", "u=1, i");
        connection.setRequestProperty("sec-ch-ua", "\"Chromium\";v=\"130\", \"Google Chrome\";v=\"130\", \"Not?A_Brand\";v=\"99\"");
        connection.setRequestProperty("sec-ch-ua-mobile", "?0");
        connection.setRequestProperty("sec-ch-ua-platform", "\"Windows\"");
        connection.setRequestProperty("sec-fetch-dest", "empty");
        connection.setRequestProperty("sec-fetch-mode", "cors");
        connection.setRequestProperty("sec-fetch-site", "cross-site");
        connection.setRequestProperty("user-agent", "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/130.0.0.0 Safari/537.36");
    }
}