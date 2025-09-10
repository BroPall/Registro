package com.naufal.registro.register;

import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.StateListDrawable;
import android.os.Bundle;
import android.text.InputType;
import android.text.method.PasswordTransformationMethod;
import android.view.Gravity;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

import com.naufal.registro.R;

public class RegisterActivity extends AppCompatActivity {

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        //MAIN LAYOUT
        LinearLayout MainLayout = new LinearLayout(this);
        MainLayout.setOrientation(LinearLayout.VERTICAL);
        MainLayout.setGravity(Gravity.CENTER_HORIZONTAL);
        MainLayout.setBackgroundResource(R.drawable.bglogin);
        MainLayout.setLayoutParams(new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.MATCH_PARENT
        ));

        //LOGO
        ImageView logo = new ImageView(this);
        logo.setImageResource(R.drawable.logo);
        LinearLayout.LayoutParams logoParams = new LinearLayout.LayoutParams(450, 450);
        logoParams.gravity = Gravity.CENTER;
        logoParams.setMargins(0, -50, 0, -50);
        logo.setLayoutParams(logoParams);
        MainLayout.addView(logo);

        //FRAME LAYOUT (KAYAK Z-INDEX YEE)
        FrameLayout frame = new FrameLayout(this);
        frame.setLayoutParams(new FrameLayout.LayoutParams(
                FrameLayout.LayoutParams.MATCH_PARENT,
                FrameLayout.LayoutParams.WRAP_CONTENT
        ));

        //LAYOUT BIRU TIPIS
        LinearLayout Birutipis = new LinearLayout(this);
        Birutipis.setOrientation(LinearLayout.VERTICAL);
        Birutipis.setGravity(Gravity.CENTER_HORIZONTAL);

        GradientDrawable glassblue = new GradientDrawable(
                GradientDrawable.Orientation.TOP_BOTTOM,
                new int[]{
                        Color.parseColor("#BFADD2FF"),
                        Color.parseColor("#80FFFFFF")
                }
        );
        glassblue.setStroke(3, Color.parseColor("#40000000"));
        glassblue.setCornerRadii(new float[]{45, 45, 45, 45, 0, 0, 0, 0});
        Birutipis.setBackground(glassblue);

        FrameLayout.LayoutParams biruParams = new FrameLayout.LayoutParams(
                FrameLayout.LayoutParams.MATCH_PARENT,
                FrameLayout.LayoutParams.WRAP_CONTENT
        );
        biruParams.setMargins(20, 0, 20, 0);
        biruParams.height = 600;
        Birutipis.setLayoutParams(biruParams);

        frame.addView(Birutipis);

        // LAYOUT FORM
        LinearLayout blueLayer = new LinearLayout(this);
        blueLayer.setOrientation(LinearLayout.VERTICAL);
        blueLayer.setGravity(Gravity.CENTER_HORIZONTAL);

        FrameLayout.LayoutParams blueParams = new FrameLayout.LayoutParams(
                FrameLayout.LayoutParams.MATCH_PARENT,
                FrameLayout.LayoutParams.WRAP_CONTENT
        );
        blueParams.setMargins(0, 30, 0, 0);
        blueLayer.setLayoutParams(blueParams);

        GradientDrawable blueBg = new GradientDrawable(
                GradientDrawable.Orientation.TOP_BOTTOM,
                new int[]{
                        Color.parseColor("#FFFFFF"),
                        Color.parseColor("#E0EEFF"),
                        Color.parseColor("#E0EEFF")
                }
        );
        blueBg.setCornerRadii(new float[]{50, 50, 50, 50, 0, 0, 0, 0});
        blueBg.setStroke(3, Color.parseColor("#40000000"));
        blueLayer.setBackground(blueBg);

        //LAYOUT FORM (Untuk Text Field dan Button, dkk)
        LinearLayout layoutForm = new LinearLayout(this);
        layoutForm.setOrientation(LinearLayout.VERTICAL);
        layoutForm.setGravity(Gravity.CENTER_HORIZONTAL);
        layoutForm.setPadding(50, 50, 50, 210);

        Typeface customFont = Typeface.SANS_SERIF;
        LinearLayout.LayoutParams paramsTextField = new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
        );
        paramsTextField.setMargins(0, 20, 0, 0);

        TextView text1 = new TextView(this);
        text1.setText("Daftarkan Akun");
        text1.setTextSize(28);
        text1.setTypeface(Typeface.SANS_SERIF, Typeface.BOLD);
        text1.setTextColor(Color.parseColor("#3576bb"));
        text1.setGravity(Gravity.CENTER);
        LinearLayout.LayoutParams paramsText1 = new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.WRAP_CONTENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
        );
        paramsText1.setMargins(0, -15, 0, 0);
        text1.setLayoutParams(paramsText1);
        layoutForm.addView(text1);

        TextView text2 = new TextView(this);
        text2.setText("Lengkapi data terlebih dahulu");
        text2.setTextSize(13);
        text2.setTypeface(Typeface.SANS_SERIF);
        text2.setTextColor(Color.parseColor("#000000"));
        text2.setGravity(Gravity.CENTER);
        LinearLayout.LayoutParams paramsText2 = new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.WRAP_CONTENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
        );
        paramsText2.setMargins(0, 0, 0, 10);
        text2.setLayoutParams(paramsText2);
        layoutForm.addView(text2);

        EditText username = new EditText(this);
        username.setHint("Username");
        username.setTypeface(customFont);
        username.setPadding(40,20,40,30);

        GradientDrawable bgusnm = new GradientDrawable();
        bgusnm.setShape(GradientDrawable.RECTANGLE);
        bgusnm.setCornerRadius(10f);
        bgusnm.setColor(Color.WHITE);
        bgusnm.setStroke(3, Color.parseColor("#50000000"));
        username.setBackground(bgusnm);

        ViewGroup.LayoutParams paramsUsername = new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
        );
        ((LinearLayout.LayoutParams) paramsUsername).setMargins(0,30,0,0);
        username.setLayoutParams(paramsUsername);
        layoutForm.addView(username);

        EditText email = new EditText(this);
        email.setHint("Email");
        email.setTypeface(customFont);
        email.setPadding(40, 20, 40, 30);

        GradientDrawable bgEmail = new GradientDrawable();
        bgEmail.setShape(GradientDrawable.RECTANGLE);
        bgEmail.setCornerRadius(10f);
        bgEmail.setStroke(3, Color.parseColor("#50000000"));
        bgEmail.setColor(Color.WHITE);
        email.setBackground(bgEmail);

        LinearLayout.LayoutParams paramsEmail = new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
        );
        paramsEmail.setMargins(0, 20, 0, 0);
        email.setLayoutParams(paramsEmail);

        layoutForm.addView(email);

        EditText password = new EditText(this);
        password.setHint("Password");
        password.setTypeface(customFont);
        password.setPadding(40, 20, 40, 30);
        password.setInputType(InputType.TYPE_CLASS_TEXT | InputType.TYPE_TEXT_VARIATION_PASSWORD);

        password.setTransformationMethod(new PasswordTransformationMethod() {
            @Override
            public CharSequence getTransformation(CharSequence source, View view) {
                password.setTypeface(customFont);
                return super.getTransformation(source, view);
            }
        });

        GradientDrawable bgPassword = new GradientDrawable();
        bgPassword.setShape(GradientDrawable.RECTANGLE);
        bgPassword.setCornerRadius(10f);
        bgPassword.setStroke(3, Color.parseColor("#50000000"));
        bgPassword.setColor(Color.WHITE);
        password.setBackground(bgPassword);
        password.setLayoutParams(paramsTextField);

        Drawable eyeOpen = getResources().getDrawable(R.drawable.hide);
        Drawable eyeClosed = getResources().getDrawable(R.drawable.show);
        int size = (int) (75 * getResources().getDisplayMetrics().density / 3);
        eyeOpen.setBounds(0, 0, size, size);
        eyeClosed.setBounds(0, 0, size, size);
        password.setCompoundDrawables(null, null, eyeClosed, null);

        password.setOnTouchListener((v, event) -> {
            if (event.getAction() == MotionEvent.ACTION_UP) {
                int drawableWidth = eyeClosed.getBounds().width();
                if (event.getRawX() >= (password.getRight() - drawableWidth - password.getPaddingRight())) {
                    if (password.getTransformationMethod() instanceof PasswordTransformationMethod) {
                        password.setTransformationMethod(null);
                        password.setCompoundDrawables(null, null, eyeOpen, null);
                    } else {
                        password.setTransformationMethod(PasswordTransformationMethod.getInstance());
                        password.setCompoundDrawables(null, null, eyeClosed, null);
                    }
                    password.setTypeface(customFont);
                    password.setSelection(password.getText().length());
                    return true;
                }
            }
            return false;
        });

        layoutForm.addView(password);

        Button submit = new Button(this);
        submit.setText("Sign Up");
        submit.setTextSize(18);
        submit.setTextColor(Color.WHITE);
        submit.setTypeface(Typeface.SANS_SERIF, Typeface.BOLD);
        submit.setAllCaps(false);
        submit.setStateListAnimator(null);

        GradientDrawable shadow = new GradientDrawable();
        shadow.setColor(Color.parseColor("#593C76BC"));
        shadow.setCornerRadius(10f);

        GradientDrawable normalGradient = new GradientDrawable(
                GradientDrawable.Orientation.LEFT_RIGHT,
                new int[]{Color.parseColor("#5A9DEE"), Color.parseColor("#3977CE")}
        );
        normalGradient.setCornerRadius(10f);
        normalGradient.setStroke(3, Color.parseColor("#4D000000"));

        GradientDrawable pressedGradient = new GradientDrawable(
                GradientDrawable.Orientation.LEFT_RIGHT,
                new int[]{Color.parseColor("#4A8DD0"), Color.parseColor("#2F66B5")}
        );
        pressedGradient.setCornerRadius(10f);

        Drawable[] layers = {shadow, normalGradient};
        LayerDrawable layerDrawable = new LayerDrawable(layers);
        layerDrawable.setLayerInset(1, 0, 0, 0, 5);

        StateListDrawable states = new StateListDrawable();
        states.addState(new int[]{android.R.attr.state_pressed}, pressedGradient);
        states.addState(new int[]{}, layerDrawable);

        submit.setBackground(states);

        LinearLayout.LayoutParams paramsBtn = new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
        );
        paramsBtn.setMargins(0, 30, 0, 0);
        submit.setLayoutParams(paramsBtn);
        submit.setElevation(8f);

        layoutForm.addView(submit);

        TextView ForgotPw = new TextView(this);
        ForgotPw.setText("Sudah memiliki akun?");
        ForgotPw.setTextSize(16);
        ForgotPw.setTypeface(Typeface.SANS_SERIF, Typeface.NORMAL);
        ForgotPw.setTextColor(Color.parseColor("#3576bb"));
        ForgotPw.setGravity(Gravity.CENTER);

        LinearLayout.LayoutParams paramsForgot = new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.WRAP_CONTENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
        );
        paramsForgot.setMargins(0, 0, 0, 0);
        ForgotPw.setLayoutParams(paramsForgot);

        layoutForm.addView(ForgotPw);

        blueLayer.addView(layoutForm);
        frame.addView(blueLayer);

        MainLayout.addView(frame);

        setContentView(MainLayout);
    }
}
