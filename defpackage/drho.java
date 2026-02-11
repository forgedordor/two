package defpackage;

import com.google.android.libraries.hats20.SurveyPromptActivity;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class drho implements Runnable {
    final /* synthetic */ SurveyPromptActivity a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public drho(SurveyPromptActivity surveyPromptActivity) {
        this.a = surveyPromptActivity;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.lang.Runnable
    public final void run() {
        SurveyPromptActivity surveyPromptActivity = this.a;
        surveyPromptActivity.q = true;
        drhw.c().b().a = false;
        surveyPromptActivity.finish();
    }
}
