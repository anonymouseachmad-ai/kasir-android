package com.example.kasir;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {
    private RecyclerView recyclerViewProducts;
    private EditText etQuantity;
    private TextView tvTotal;
    private Button btnAddProduct, btnCheckout, btnHistory;
    private ProductAdapter productAdapter;
    private List<Product> productList;
    private double totalAmount = 0;
    private int currentProductPosition = -1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        initViews();
        setupRecyclerView();
        loadProducts();
        setupListeners();
    }

    private void initViews() {
        recyclerViewProducts = findViewById(R.id.recyclerViewProducts);
        etQuantity = findViewById(R.id.etQuantity);
        tvTotal = findViewById(R.id.tvTotal);
        btnAddProduct = findViewById(R.id.btnAddProduct);
        btnCheckout = findViewById(R.id.btnCheckout);
        btnHistory = findViewById(R.id.btnHistory);
        productList = new ArrayList<>();
    }

    private void setupRecyclerView() {
        productAdapter = new ProductAdapter(productList, position -> {
            currentProductPosition = position;
            etQuantity.requestFocus();
        });
        recyclerViewProducts.setLayoutManager(new LinearLayoutManager(this));
        recyclerViewProducts.setAdapter(productAdapter);
    }

    private void loadProducts() {
        // Sample products - in real app, load from database
        productList.add(new Product(1, "Kopi", 15000));
        productList.add(new Product(2, "Teh", 10000));
        productList.add(new Product(3, "Nasi Goreng", 25000));
        productList.add(new Product(4, "Mie Goreng", 20000));
        productList.add(new Product(5, "Air Mineral", 5000));
        productAdapter.notifyDataSetChanged();
    }

    private void setupListeners() {
        btnAddProduct.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, AddProductActivity.class);
            startActivity(intent);
        });

        btnCheckout.setOnClickListener(v -> processCheckout());
        
        btnHistory.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, TransactionHistoryActivity.class);
            startActivity(intent);
        });
    }

    private void processCheckout() {
        if (totalAmount == 0) {
            Toast.makeText(this, "Keranjang kosong!", Toast.LENGTH_SHORT).show();
            return;
        }
        
        String totalText = String.format("Total: Rp %,.0f", totalAmount);
        Toast.makeText(this, "Checkout: " + totalText, Toast.LENGTH_SHORT).show();
        
        // Reset
        totalAmount = 0;
        updateTotal();
        clearCart();
    }

    private void updateTotal() {
        tvTotal.setText(String.format("Total: Rp %,.0f", totalAmount));
    }

    private void clearCart() {
        for (Product product : productList) {
            product.setQuantity(0);
        }
        productAdapter.notifyDataSetChanged();
    }

    public void addToCart(int position, int quantity) {
        if (quantity > 0) {
            Product product = productList.get(position);
            product.setQuantity(quantity);
            totalAmount = 0;
            for (Product p : productList) {
                totalAmount += p.getPrice() * p.getQuantity();
            }
            updateTotal();
            etQuantity.setText("");
            Toast.makeText(this, product.getName() + " ditambahkan", Toast.LENGTH_SHORT).show();
        }
    }
}
