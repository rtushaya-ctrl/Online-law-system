package com.example.onlinelawsystem.ui;

import android.app.Dialog;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AlertDialog;
import androidx.fragment.app.DialogFragment;

import com.example.onlinelawsystem.R;
import com.example.onlinelawsystem.model.CaseRequest;
import com.example.onlinelawsystem.repository.LawSystemRepository;
import com.google.android.material.textfield.TextInputEditText;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public class NewCaseDialogFragment extends DialogFragment {

    public interface OnCaseSubmittedListener {
        void onCaseSubmitted();
    }

    private OnCaseSubmittedListener listener;

    public void setOnCaseSubmittedListener(OnCaseSubmittedListener listener) {
        this.listener = listener;
    }

    @NonNull
    @Override
    public Dialog onCreateDialog(@Nullable Bundle savedInstanceState) {
        AlertDialog.Builder builder = new AlertDialog.Builder(requireContext());
        LayoutInflater inflater = requireActivity().getLayoutInflater();
        View view = inflater.inflate(R.layout.dialog_new_case, null);

        TextInputEditText etTitle = view.findViewById(R.id.et_case_title);
        TextInputEditText etDesc = view.findViewById(R.id.et_case_desc);
        TextInputEditText etName = view.findViewById(R.id.et_client_name);
        TextInputEditText etPhone = view.findViewById(R.id.et_client_phone);
        Spinner spinnerCat = view.findViewById(R.id.spinner_category);

        String[] categories = {"Civil Law", "Criminal Law", "Property & Real Estate", "Corporate & Startup", "Cyber & Fraud", "Family Law"};
        ArrayAdapter<String> catAdapter = new ArrayAdapter<>(requireContext(), android.R.layout.simple_spinner_item, categories);
        catAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerCat.setAdapter(catAdapter);

        view.findViewById(R.id.btn_cancel).setOnClickListener(v -> dismiss());

        view.findViewById(R.id.btn_submit_case).setOnClickListener(v -> {
            String title = etTitle.getText() != null ? etTitle.getText().toString().trim() : "";
            String desc = etDesc.getText() != null ? etDesc.getText().toString().trim() : "";
            String name = etName.getText() != null ? etName.getText().toString().trim() : "";
            String phone = etPhone.getText() != null ? etPhone.getText().toString().trim() : "";
            String category = spinnerCat.getSelectedItem().toString();

            if (title.isEmpty() || desc.isEmpty() || name.isEmpty() || phone.isEmpty()) {
                Toast.makeText(requireContext(), "Please fill in all fields", Toast.LENGTH_SHORT).show();
                return;
            }

            String id = "C" + (100 + LawSystemRepository.getInstance().getCaseRequests().size() + 1);
            String date = new SimpleDateFormat("dd MMM yyyy", Locale.getDefault()).format(new Date());

            CaseRequest newReq = new CaseRequest(id, title, category, desc, name, phone, "Pending", date, "Unassigned");
            LawSystemRepository.getInstance().addCaseRequest(newReq);

            Toast.makeText(requireContext(), "Case Query Submitted Successfully!", Toast.LENGTH_LONG).show();

            if (listener != null) {
                listener.onCaseSubmitted();
            }
            dismiss();
        });

        builder.setView(view);
        return builder.create();
    }
}
