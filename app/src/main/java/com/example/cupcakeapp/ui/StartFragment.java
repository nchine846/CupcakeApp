package com.example.cupcakeapp.ui;

import android.app.AlertDialog;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.NumberPicker;

import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import androidx.navigation.Navigation;

import com.example.cupcakeapp.R;
import com.example.cupcakeapp.model.OrderViewModel;

public class StartFragment extends Fragment {

    private OrderViewModel viewModel;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {

        View view = inflater.inflate(R.layout.fragment_start, container, false);

        viewModel = new ViewModelProvider(requireActivity()).get(OrderViewModel.class);

        Button btn = view.findViewById(R.id.btn_select_quantity);

        btn.setOnClickListener(v -> {

            NumberPicker picker = new NumberPicker(getContext());
            picker.setMinValue(1);
            picker.setMaxValue(15);

            new AlertDialog.Builder(getContext())
                    .setTitle("Select cupcakes")
                    .setView(picker)
                    .setPositiveButton("OK", (dialog, which) -> {

                        int quantity = picker.getValue();
                        viewModel.setQuantity(quantity);

                        Navigation.findNavController(v)
                                .navigate(R.id.action_start_to_flavor);
                    })
                    .setNegativeButton("Cancel", null)
                    .show();
        });

        return view;
    }
}