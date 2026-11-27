package com.example.cluckduck.screens.landing;

import androidx.lifecycle.ViewModelProvider;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;

import com.example.cluckduck.R;
import com.example.cluckduck.core.BaseFragment;
import com.example.cluckduck.screens.landing.LandingFragment;
import com.example.cluckduck.screens.landing.LandingViewModel;
import com.example.cluckduck.screens.login.LoginFragment;
import com.example.cluckduck.screens.register.RegisterFragment;

public class LandingFragment extends BaseFragment<LandingViewModel> {


    Button btnToLogin, btnToReg;
    public static LandingFragment newInstance(){
        return new LandingFragment();
    }
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_landing, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view,@Nullable Bundle savedInstanceState) {
        super.onViewCreated(view , savedInstanceState);
        viewModel = getViewModel(LandingViewModel.class);
        btnToLogin = view.findViewById(R.id.btn_landing_to_login);
        btnToReg = view.findViewById(R.id.btn_landing_to_register);

        btnToLogin.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                navigationHost.navigateTo(LoginFragment.newInstance(), true);
            }
        });

        btnToReg.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                navigationHost.navigateTo(RegisterFragment.newInstance(), true);
            }
        });
    }



    @NonNull
    @Override
    protected String getTitle() {
        return "";
    }

    @Override
    protected boolean shouldShowBackButton() {
        return false;

    }
}