package com.example.cupcakeapp.ui;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.RadioButton;
import android.widget.RadioGroup;

import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import androidx.navigation.fragment.NavHostFragment;

import com.example.cupcakeapp.R;
import com.example.cupcakeapp.model.OrderViewModel;

import java.util.List;

public class PickupFragment extends Fragment {

    private OrderViewModel viewModel;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {

        View view = inflater.inflate(R.layout.fragment_pickup, container, false);

        viewModel = new ViewModelProvider(requireActivity()).get(OrderViewModel.class);

        RadioGroup radioGroup = view.findViewById(R.id.radioGroup);

        // ===== TẠO NGÀY =====
        radioGroup.removeAllViews(); // thêm dòng này trước khi add
        List<String> dates = viewModel.getPickupOptions();

        for (String date : dates) {
            RadioButton rb = new RadioButton(getContext());
            rb.setText(date);
            radioGroup.addView(rb);
        }

        Button btnNext = view.findViewById(R.id.btn_next);
        Button btnCancel = view.findViewById(R.id.btn_cancel);

        btnNext.setOnClickListener(v -> {

            int id = radioGroup.getCheckedRadioButtonId();

            if (id != -1) {
                RadioButton selected = view.findViewById(id);

                viewModel.setDate(selected.getText().toString());

                NavHostFragment.findNavController(this)
                        .navigate(R.id.action_pickup_to_summary);
            }
        });

        btnCancel.setOnClickListener(v -> {
            viewModel.resetOrder();

            NavHostFragment.findNavController(this)
                    .navigate(R.id.startFragment);
        });

        return view;
    }
}