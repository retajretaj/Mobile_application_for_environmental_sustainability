package com.example.environmental_sustainability;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.RadioGroup;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.environmental_sustainability.R;

public class Qqqq extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_qqqq);

        Button submitButton = findViewById(R.id.submit_button);

        submitButton.setOnClickListener(v -> {
            int score = calculateScore();

            if (score == -1) {
                Toast.makeText(this, "Please answer all questions!", Toast.LENGTH_LONG).show();
                return;
            }

            Intent intent = new Intent(Qqqq.this, Scoree.class);
            intent.putExtra("score", score); // إرسال النتيجة عبر Intent
            startActivity(intent);
            finish();
        });
    }

    private int calculateScore() {
        int score = 0;

        int[] radioGroupIds = {
                R.id.question1_group,
                R.id.question2_group,
                R.id.question3_group,
                R.id.question4_group,
                R.id.question5_group,
                R.id.question6_group,
                R.id.question7_group,
                R.id.question8_group,
                R.id.question9_group,
                R.id.question10_group
        };

        int[] correctAnswerIds = {
                R.id.correct_answer1,
                R.id.correct_answer2,
                R.id.correct_answer3,
                R.id.correct_answer4,
                R.id.correct_answer5,
                R.id.correct_answer6,
                R.id.correct_answer7,
                R.id.correct_answer8,
                R.id.correct_answer9,
                R.id.correct_answer10
        };

        for (int i = 0; i < radioGroupIds.length; i++) {
            int result = checkAnswer(radioGroupIds[i], correctAnswerIds[i]);
            if (result == -1) {
                return -1;
            }
            score += result;
        }

        return score;
    }

    private int checkAnswer(int radioGroupId, int correctAnswerId) {
        RadioGroup radioGroup = findViewById(radioGroupId);
        if (radioGroup == null) {
            return 0;
        }

        int selectedId = radioGroup.getCheckedRadioButtonId();
        if (selectedId == -1) {
            return -1;
        }

        return (selectedId == correctAnswerId) ? 1 : 0;
    }
}
