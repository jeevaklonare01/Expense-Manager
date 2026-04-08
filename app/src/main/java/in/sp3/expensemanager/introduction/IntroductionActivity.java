package in.sp3.expensemanager.introduction;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import in.sp3.expensemanager.R;
import in.sp3.expensemanager.databinding.ActivityIntroductionBinding;
import in.sp3.expensemanager.homepage.HomepageActivity;

public class IntroductionActivity extends AppCompatActivity {

    private ActivityIntroductionBinding mBinding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        mBinding = ActivityIntroductionBinding.inflate(getLayoutInflater());
        setContentView(mBinding.getRoot());

        mBinding.btnGetStarted.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(IntroductionActivity.this, HomepageActivity.class);
                startActivity(intent);
            }
        });
    }
}