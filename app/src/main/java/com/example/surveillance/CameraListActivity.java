package com.example.surveillance;

import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.RecyclerView;

import com.example.surveillance.adapter.CameraAdapter;

public class CameraListActivity extends AppCompatActivity {

    private CameraListViewModel viewModel;
    private RecyclerView recyclerView;
    private LinearLayout tabContainer;
    private View emptyView, loadingView;
    private ImageView ivFilter;
    private EditText etSearch;
    private CameraAdapter adapter;
    private String selectedTab = "全部";


//    @Override
//    public View onCreateView(LayoutInflater inflater,ViewGroup container,Bundle savedInstanceState) {
//        return inflater.inflate(R.layout.fragment_camera_list, container, false);
//    }
//
//    @Override
//    public void onViewCreated(View view, Bundle savedInstanceState) {
//        super.onViewCreated(view, savedInstanceState);
//        viewModel = new ViewModelProvider(this).get(CameraListViewModel.class);
//
//        recyclerView = view.findViewById(R.id.recyclerView);
//        tabContainer = view.findViewById(R.id.tabContainer);
//        emptyView = view.findViewById(R.id.emptyView);
//        loadingView = view.findViewById(R.id.loadingView);
//        ivFilter = view.findViewById(R.id.ivFilter);
//        etSearch = view.findViewById(R.id.etSearch);
//
//        adapter = new CameraAdapter();
//        recyclerView.setLayoutManager(new GridLayoutManager(requireContext(), 3));
//        recyclerView.setAdapter(adapter);
//
//        etSearch.addTextChangedListener(new android.text.TextWatcher() {
//            @Override public void beforeTextChanged(CharSequence s, int start, int count, int after) {}
//            @Override public void onTextChanged(CharSequence s, int start, int before, int count) {}
//            @Override public void afterTextChanged(android.text.Editable s) {
//                viewModel.search(s.toString().trim());
//            }
//        });
//
//        observeData();
//    }
//
//    private void setupTabs(List<GroupEntity> groups) {
//        tabContainer.removeAllViews();
//        tabContainer.addView(createTabItem("全部", selectedTab.equals("全部")));
//        if (groups != null) {
//            for (GroupEntity group : groups) {
//                String name = group.getName();
//                tabContainer.addView(createTabItem(name, selectedTab.equals(name)));
//            }
//        }
//    }
//
//    private View createTabItem(String text, boolean selected) {
//        TextView tv = new TextView(requireContext());
//        tv.setText(text);
//        tv.setGravity(android.view.Gravity.CENTER);
//        tv.setTextSize(13);
//        tv.setSingleLine(true);
//        tv.setPadding(24, 8, 24, 8);
//
//        if (selected) {
//            tv.setTextColor(ContextCompat.getColor(requireContext(), R.color.tab_active));
//            tv.setTypeface(null, android.graphics.Typeface.BOLD);
//        } else {
//            tv.setTextColor(0xFF999999);
//            tv.setTypeface(null, android.graphics.Typeface.NORMAL);
//        }
//
//        tv.setOnClickListener(v -> {
//            selectedTab = text;
//            setupTabs(viewModel.getGroups().getValue());
//            if ("全部".equals(text)) {
//                viewModel.filterByGroup(null);
//            } else {
//                List<GroupEntity> groups = viewModel.getGroups().getValue();
//                if (groups != null) {
//                    for (GroupEntity g : groups) {
//                        if (text.equals(g.getName())) {
//                            viewModel.filterByGroup(g.getGroupId());
//                            break;
//                        }
//                    }
//                }
//            }
//        });
//        return tv;
//    }
//
//    private void observeData() {
//        viewModel.getCameraList().observe(getViewLifecycleOwner(), result -> {
//            loadingView.setVisibility(View.GONE);
//            switch (result.status) {
//                case SUCCESS:
//                    adapter.setData(result.data);
//                    recyclerView.setVisibility(View.VISIBLE);
//                    emptyView.setVisibility(result.data == null || result.data.isEmpty() ? View.VISIBLE : View.GONE);
//                    break;
//                case ERROR:
//                    emptyView.setVisibility(View.VISIBLE);
//                    break;
//                case LOADING:
//                    loadingView.setVisibility(View.VISIBLE);
//                    recyclerView.setVisibility(View.GONE);
//                    break;
//            }
//        });
//
//        viewModel.getGroups().observe(getViewLifecycleOwner(), groups -> {
//            if (groups != null) setupTabs(groups);
//        });
//
//        viewModel.loadData();
//    }
}
