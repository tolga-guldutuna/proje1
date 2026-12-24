package com.example.tolga.mortgagagag;

        import android.app.Activity;
        import android.os.Bundle;
        import android.widget.EditText;
        import android.widget.SeekBar;
        import android.widget.TextView;
        import android.widget.Toast;
        import java.text.DecimalFormat;

public class MainActivity extends Activity {
    private EditText HomeValue;
    private EditText Purchasprice;
    private EditText InterestRate;
    private SeekBar seekbar;
    private TextView MonthlyPayment;
    private TextView TotalAmountofDebt;
    private TextView Capital;
    private TextView DistinctionBetween;
    private TextView years;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        seekbar= (SeekBar) findViewById(R.id.seekBar);
        years = (TextView) findViewById(R.id.TextView);
        HomeValue = (EditText) findViewById(R.id.HomeValue);
        Purchasprice = (EditText) findViewById(R.id.Purchasprice);
        InterestRate = (EditText) findViewById(R.id.InterestRate);
        MonthlyPayment = (TextView) findViewById(R.id.MonthlyPayment);
        TotalAmountofDebt = (TextView) findViewById(R.id.TotatAmonutofDebt);
        Capital = (TextView) findViewById(R.id.Capital);
        DistinctionBetween = (TextView) findViewById(R.id.DistinctionBetween);

        seekbar.setMax(30);

        seekbar.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {

            public void onStopTrackingTouch(SeekBar seekBar) {
                showResult();
            }

            public void onStartTrackingTouch(SeekBar seekBar) {
            }

            public void onProgressChanged(SeekBar seekBar, int progress,
                                          boolean fromUser) {
                years.setText("SeekBar Değeri : " + progress);
            }
        });



    }


    private void showResult() {
        Mortgage loan;
        try {
            loan = new Mortgage(
                    Integer.parseInt(HomeValue.getText().toString()),
                    Integer.parseInt(Purchasprice.getText().toString()),
                    Integer.parseInt(InterestRate.getText().toString()),
                    seekbar.getProgress());
        } catch (IllegalArgumentException e) {
            // Covers empty or non-numeric fields too: NumberFormatException is a subclass.
            Toast.makeText(this, "Please enter valid loan values", Toast.LENGTH_LONG).show();
            return;
        }
        DecimalFormat money = new DecimalFormat("0.00");
        MonthlyPayment.setText(money.format(loan.monthlyPayment));
        TotalAmountofDebt.setText(money.format(loan.totalPayment));
        Capital.setText(money.format(loan.principal));
        DistinctionBetween.setText(money.format(loan.totalInterest));
    }
}
