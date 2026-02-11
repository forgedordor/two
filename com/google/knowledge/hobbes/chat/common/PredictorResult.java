package com.google.knowledge.hobbes.chat.common;

/* compiled from: PG */
/* loaded from: classes5.dex */
public class PredictorResult {

    /* compiled from: PG */
    public static class BooleanPrediction extends Prediction {
        public boolean indicator;

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public BooleanPrediction(boolean z, float f) {
            super(f);
            this.indicator = z;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        @Override // com.google.knowledge.hobbes.chat.common.PredictorResult.Prediction
        protected Object getValue() {
            return Boolean.valueOf(this.indicator);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        @Override // com.google.knowledge.hobbes.chat.common.PredictorResult.Prediction
        public String toString() {
            return String.format("(Indicator, score): (%b, %f)", Boolean.valueOf(this.indicator), Float.valueOf(this.score));
        }
    }

    /* compiled from: PG */
    public static abstract class Prediction {
        public float score;

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public Prediction(float f) {
            this.score = f;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public boolean equals(Object obj) {
            if (!(obj instanceof Prediction)) {
                return false;
            }
            Prediction prediction = (Prediction) obj;
            return getValue().equals(prediction.getValue()) && this.score == prediction.score;
        }

        protected abstract Object getValue();

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public int hashCode() {
            return getValue().hashCode() + ((int) (this.score * 100.0f));
        }

        public abstract String toString();
    }

    /* compiled from: PG */
    public static class TextPrediction extends Prediction {
        public final int end;
        public final int start;
        public String text;

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public TextPrediction(String str, float f) {
            this(str, f, -1, -1);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        @Override // com.google.knowledge.hobbes.chat.common.PredictorResult.Prediction
        protected Object getValue() {
            return this.text;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        @Override // com.google.knowledge.hobbes.chat.common.PredictorResult.Prediction
        public String toString() {
            return this.start != -1 ? String.format("(Text with score and span): (%s, %f, [%d, %d))", this.text, Float.valueOf(this.score), Integer.valueOf(this.start), Integer.valueOf(this.end)) : String.format("(Text, score): (%s, %f)", this.text, Float.valueOf(this.score));
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public TextPrediction(String str, float f, int i, int i2) {
            super(f);
            this.text = str;
            this.start = i;
            this.end = i2;
        }
    }

    /* compiled from: PG */
    public static final class Types {
        public static final String REPLY_SUGGESTION = "REPLY_SUGGESTION";

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        private Types() {
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private PredictorResult() {
    }
}
