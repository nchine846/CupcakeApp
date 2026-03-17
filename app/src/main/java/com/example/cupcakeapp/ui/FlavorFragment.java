package com.example.cupcakeapp.ui;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RadioButton;
import android.widget.RadioGroup;

import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import androidx.navigation.fragment.NavHostFragment;

import com.example.cupcakeapp.R;
import com.example.cupcakeapp.model.OrderViewModel;

public class FlavorFragment extends Fragment {

    private OrderViewModel viewModel;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {

        View view = inflater.inflate(R.layout.fragment_flavor, container, false);

        viewModel = new ViewModelProvider(requireActivity()).get(OrderViewModel.class);

        RadioGroup group = view.findViewById(R.id.radioGroup);

        view.findViewById(R.id.btn_next).setOnClickListener(v -> {

            int id = group.getCheckedRadioButtonId();

            if (id != -1) {
                RadioButton selected = view.findViewById(id);

                viewModel.setFlavor(selected.getText().toString());

                NavHostFragment.findNavController(this)
                        .navigate(R.id.action_flavor_to_pickup);
            }
        });

        return view;
    }
}