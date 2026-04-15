package com.sparep.srs;

import java.util.Date;

public class FSRSEngine {
    // Default FSRS weights (v4 simplified)
    private double[] w = {0.4, 0.6, 2.4, 5.8, 4.93, 0.94, 0.86, 0.01, 1.49, 0.14, 0.94, 2.18, 0.05, 0.34, 1.26, 0.29, 2.61};

    public static class CardState {
        public double difficulty;
        public double stability;
        public int interval;
        public int lapses;
        public int reviews;
        public long scheduledAt;

        public CardState(double difficulty, double stability, int interval, int lapses, int reviews, long scheduledAt) {
            this.difficulty = difficulty;
            this.stability = stability;
            this.interval = interval;
            this.lapses = lapses;
            this.reviews = reviews;
            this.scheduledAt = scheduledAt;
        }
    }

    public CardState nextState(CardState current, int rating, long now) {
        double d = current.difficulty;
        double s = current.stability;
        int interval = current.interval;
        int lapses = current.lapses;
        int reviews = current.reviews + 1;

        if (reviews == 1) {
            // Initial stability
            s = initStability(rating);
            d = initDifficulty(rating);
        } else {
            double elapsedDays = (now - current.scheduledAt + (long)interval * 86400000L) / 86400000.0;
            elapsedDays = Math.max(elapsedDays, 0);
            double retrievability = Math.exp(Math.log(0.9) * elapsedDays / s);

            if (rating == 1) { // Again
                lapses++;
                s = nextForgetStability(d, s, retrievability);
            } else {
                s = nextRecallStability(d, s, retrievability, rating);
            }
            d = nextDifficulty(d, rating);
        }

        d = Math.max(1.0, Math.min(10.0, d));
        interval = (int) Math.round(s * Math.log(0.9) / Math.log(0.9)); // Simplified interval = stability for 90% retrievability
        interval = Math.max(1, interval);

        long scheduledAt = now + (long) interval * 86400000L;

        return new CardState(d, s, interval, lapses, reviews, scheduledAt);
    }

    private double initStability(int rating) {
        return Math.max(0.1, w[rating - 1]);
    }

    private double initDifficulty(int rating) {
        return Math.max(1.0, Math.min(10.0, w[4] - w[5] * (rating - 3)));
    }

    private double nextRecallStability(double d, double s, double r, int rating) {
        double hardPenalty = (rating == 2) ? w[15] : 1.0;
        double easyBonus = (rating == 4) ? w[16] : 1.0;
        return s * (1 + Math.exp(w[8]) * (11 - d) * Math.pow(s, -w[9]) * (Math.exp((1 - r) * w[10]) - 1) * hardPenalty * easyBonus);
    }

    private double nextForgetStability(double d, double s, double r) {
        return w[11] * Math.pow(d, -w[12]) * (Math.pow(s + 1, w[13]) - 1) * Math.exp((1 - r) * w[14]);
    }

    private double nextDifficulty(double d, int rating) {
        return d - w[6] * (rating - 3);
    }
}
