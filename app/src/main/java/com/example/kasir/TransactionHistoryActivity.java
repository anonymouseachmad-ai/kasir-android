package com.example.kasir;

import android.os.Bundle;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class TransactionHistoryActivity extends AppCompatActivity {
    private TextView tvHistory;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_transaction_history);

        tvHistory = findViewById(R.id.tvHistory);
        // Load transaction history from database
        tvHistory.setText("Riwayat transaksi akan ditampilkan di sini");
    }
}
