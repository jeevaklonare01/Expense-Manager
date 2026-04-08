package in.sp3.expensemanager.homepage;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;

import in.sp3.expensemanager.R;
import in.sp3.expensemanager.databinding.ActivityHomepageBinding;
import in.sp3.expensemanager.expense.AddExpenseActivity;

public class HomepageActivity extends AppCompatActivity {

    private ActivityHomepageBinding mBinding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        mBinding = ActivityHomepageBinding.inflate(getLayoutInflater());
        setContentView(mBinding.getRoot());

        mBinding.fabAddExpense.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(HomepageActivity.this, AddExpenseActivity.class);
                startActivity(intent);
            }
        });
    }
}