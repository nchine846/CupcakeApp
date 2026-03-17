package com.example.cupcakeapp.ui;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;

import com.example.cupcakeapp.R;
import com.example.cupcakeapp.model.OrderViewModel;

public class SummaryFragment extends Fragment {

    private OrderViewModel viewModel;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {

        View view = inflater.inflate(R.layout.fragment_summary, container, false);

        viewModel = new ViewModelProvider(requireActivity()).get(OrderViewModel.class);

        ((TextView) view.findViewById(R.id.txt_quantity))
                .setText("Quantity: " + viewModel.getQuantity());

        ((TextView) view.findViewById(R.id.txt_flavor))
                .setText("Flavor: " + viewModel.getFlavor());

        ((TextView) view.findViewById(R.id.txt_date))
                .setText("Date: " + viewModel.getDate());

        ((TextView) view.findViewById(R.id.txt_price))
                .setText("Price: $" + String.format("%.2f", viewModel.getPrice()));

        view.findViewById(R.id.btn_send).setOnClickListener(v -> sendOrder());

        return view;
    }

    private void sendOrder() {

        String order = "Cupcake Order\n"
                + "Quantity: " + viewModel.getQuantity() + "\n"
                + "Flavor: " + viewModel.getFlavor() + "\n"
                + "Date: " + viewModel.getDate() + "\n"
                + "Price: $" + viewModel.getPrice();

        Intent intent = new Intent(Intent.ACTION_SEND);
        intent.setType("text/plain");
        intent.putExtra(Intent.EXTRA_TEXT, order);

        startActivity(Intent.createChooser(intent, "Send Order"));
    }
}