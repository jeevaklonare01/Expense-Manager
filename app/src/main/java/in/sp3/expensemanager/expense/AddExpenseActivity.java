package in.sp3.expensemanager.expense;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;

import in.sp3.expensemanager.R;
import in.sp3.expensemanager.databinding.ActivityAddExpenseBinding;

public class AddExpenseActivity extends AppCompatActivity {

    private ActivityAddExpenseBinding mBinding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        mBinding = ActivityAddExpenseBinding.inflate(getLayoutInflater());
        setContentView(mBinding.getRoot());
    }
}