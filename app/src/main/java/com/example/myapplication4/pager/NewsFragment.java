package com.example.myapplication4.pager;

import android.os.AsyncTask;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.example.myapplication4.R;
import com.example.myapplication4.entity.news;
import com.google.gson.Gson;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;

public class NewsFragment extends Fragment {
    private static final String TAG = "NewsFragment";
    private RecyclerView recyclerView;
    private NewsAdapter newsAdapter;
    private List<news> newsList = new ArrayList<>();
    // 聚合数据头条新闻 API Key
    private static final String APP_KEY = "294d82a52e3b33d165c44d357935fa4f";
    // 聚合数据头条新闻 API 地址
    private static final String NEWS_API_URL = "http://v.juhe.cn/toutiao/index?type=top&key=" + APP_KEY;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_news, container, false);
        recyclerView = view.findViewById(R.id.recyclerViewNotes);
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        
        // 先设置一个空适配器
        newsAdapter = new NewsAdapter(getContext(), newsList);
        recyclerView.setAdapter(newsAdapter);
        
        // 获取新闻数据
        new FetchNewsTask().execute(NEWS_API_URL);
        return view;
    }

    private class FetchNewsTask extends AsyncTask<String, Void, List<news>> {
        @Override
        protected List<news> doInBackground(String... urls) {
            OkHttpClient client = new OkHttpClient();
            Request request = new Request.Builder()
                    .url(urls[0])
                    .build();
            try {
                Response response = client.newCall(request).execute();
                Log.d(TAG, "API Response Code: " + response.code());
                if (response.isSuccessful() && response.body() != null) {
                    String responseData = response.body().string();
                    Log.d(TAG, "API Response Data Length: " + responseData.length() + " characters");
                    Log.d(TAG, "API Response Data Sample: " + responseData.substring(0, Math.min(200, responseData.length())) + "...");
                    
                    // 解析JSON响应
                    try {
                        Gson gson = new Gson();
                        JsonObject jsonObject = gson.fromJson(responseData, JsonObject.class);
                        
                        // 检查聚合数据API的返回格式
                        if (jsonObject.has("result") && jsonObject.get("result").isJsonObject()) {
                            JsonObject resultObject = jsonObject.getAsJsonObject("result");
                            if (resultObject.has("data") && resultObject.get("data").isJsonArray()) {
                                JsonArray dataArray = resultObject.getAsJsonArray("data");
                                List<news> newsList = new ArrayList<>();
                                
                                for (int i = 0; i < dataArray.size(); i++) {
                                    JsonObject newsItem = dataArray.get(i).getAsJsonObject();
                                    String title = newsItem.has("title") ? newsItem.get("title").getAsString() : "未命名新闻";
                                    
                                    // 尝试获取实际内容字段，聚合数据API的具体字段名
                                    String content = "";
                                    // 检查聚合数据API常用的内容字段名
                                    if (newsItem.has("digest")) {
                                        content = newsItem.get("digest").getAsString();
                                    } else if (newsItem.has("abstract")) {
                                        content = newsItem.get("abstract").getAsString();
                                    } else if (newsItem.has("content")) {
                                        content = newsItem.get("content").getAsString();
                                    } else if (newsItem.has("description")) {
                                        content = newsItem.get("description").getAsString();
                                    } else if (newsItem.has("body")) {
                                        content = newsItem.get("body").getAsString();
                                    } else {
                                        // 自定义模拟内容，确保显示的是有意义的文本，而不仅仅是时间
                                        content = "这是关于\"" + title + "\"的详细报道，点击查看完整内容。";
                                    }
                                    
                                    // 构建最终内容，将来源和时间作为补充信息
                                    StringBuilder finalContent = new StringBuilder(content);
                                    if (newsItem.has("source") || newsItem.has("date")) {
                                        finalContent.append("\n\n");
                                        if (newsItem.has("source")) {
                                            finalContent.append("来源: " + newsItem.get("source").getAsString());
                                        }
                                        if (newsItem.has("date")) {
                                            if (newsItem.has("source")) finalContent.append(" | ");
                                            finalContent.append(newsItem.get("date").getAsString());
                                        }
                                    }
                                    
                                    newsList.add(new news(title, finalContent.toString()));
                                }
                                return newsList;
                            }
                        }
                    } catch (Exception e) {
                        Log.e(TAG, "Error parsing JSON: " + e.getMessage());
                    }
                    
                    // 如果API解析失败，返回模拟数据
                    return getMockNewsData();
                } else {
                    Log.e(TAG, "API Request Failed: " + response.message());
                    // 返回模拟数据
                    return getMockNewsData();
                }
            } catch (IOException e) {
                Log.e(TAG, "Error fetching news: " + e.getMessage());
                e.printStackTrace();
                // 返回模拟数据
                return getMockNewsData();
            }
        }

        @Override
        protected void onPostExecute(List<news> resultNewsList) {
            if (getActivity() == null) {
                return;
            }
            
            // 更新新闻列表
            if (resultNewsList != null && !resultNewsList.isEmpty()) {
                Log.d(TAG, "Received " + resultNewsList.size() + " news items");
                newsList.clear();
                newsList.addAll(resultNewsList);
                newsAdapter.notifyDataSetChanged();
            } else {
                Log.e(TAG, "No news data available");
                // 确保即使没有数据也能显示模拟内容
                if (newsList.isEmpty()) {
                    newsList.addAll(getMockNewsData());
                    newsAdapter.notifyDataSetChanged();
                }
            }
        }
        
        // 提供模拟数据，确保列表始终有内容显示
        private List<news> getMockNewsData() {
            List<news> mockNews = new ArrayList<>();
            mockNews.add(new news("今日头条", "这是第一条模拟新闻内容，用于演示界面显示效果。"));
            mockNews.add(new news("科技动态", "最新科技发展趋势，人工智能技术持续创新。"));
            mockNews.add(new news("体育赛事", "体育新闻报道，国内外重要赛事最新动态。"));
            mockNews.add(new news("娱乐资讯", "娱乐明星最新动态，影视音乐作品推荐。"));
            mockNews.add(new news("财经信息", "财经市场分析，投资机会解读。"));
            return mockNews;
        }
    }
}