package defpackage;

import android.os.Bundle;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class ecsl extends ecvw {
    public final expq a;
    public final ecqp b;
    public final boolean c;
    public final Integer d;
    public final String e;
    public final exqw f;
    public final int g;
    public final Integer h;
    public final ecpo i;
    public final boolean j;
    public final boolean k;
    public final ecqu l;
    public final Bundle m;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ecsl(expq expqVar, ecqp ecqpVar, boolean z, Integer num, String str, exqw exqwVar, int i, Integer num2, ecpo ecpoVar, boolean z2, boolean z3, ecqu ecquVar, Bundle bundle) {
        this.a = expqVar;
        this.b = ecqpVar;
        this.c = z;
        this.d = num;
        this.e = str;
        this.f = exqwVar;
        this.g = i;
        this.h = num2;
        this.i = ecpoVar;
        this.j = z2;
        this.k = z3;
        this.l = ecquVar;
        this.m = bundle;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ecvw
    public final int a() {
        return this.g;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ecvw
    public final Bundle b() {
        return this.m;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ecvw
    public final ecpo c() {
        return this.i;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ecvw
    public final ecqp d() {
        return this.b;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ecvw
    public final ecqu e() {
        return this.l;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        Integer num;
        if (obj == this) {
            return true;
        }
        if (obj instanceof ecvw) {
            ecvw ecvwVar = (ecvw) obj;
            if (this.a.equals(ecvwVar.f()) && this.b.equals(ecvwVar.d()) && this.c == ecvwVar.l()) {
                ecvwVar.n();
                Integer num2 = this.d;
                if (num2 != null ? num2.equals(ecvwVar.i()) : ecvwVar.i() == null) {
                    if (this.e.equals(ecvwVar.j()) && this.f.equals(ecvwVar.g()) && this.g == ecvwVar.a() && ((num = this.h) != null ? num.equals(ecvwVar.h()) : ecvwVar.h() == null) && this.i.equals(ecvwVar.c()) && this.j == ecvwVar.k() && this.k == ecvwVar.m() && this.l.equals(ecvwVar.e()) && this.m.equals(ecvwVar.b())) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ecvw
    public final expq f() {
        return this.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ecvw
    public final exqw g() {
        return this.f;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ecvw
    public final Integer h() {
        return this.h;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        int iHashCode = ((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b.hashCode();
        Integer num = this.d;
        int iHashCode2 = ((((((((((((iHashCode * 1000003) ^ (true != this.c ? 1237 : 1231)) * 1000003) ^ 1237) * 1000003) ^ (num == null ? 0 : num.hashCode())) * 1000003) ^ this.e.hashCode()) * 1000003) ^ this.f.hashCode()) * 1000003) ^ this.g) * 1000003;
        Integer num2 = this.h;
        return ((((((((((iHashCode2 ^ (num2 != null ? num2.hashCode() : 0)) * 1000003) ^ this.i.hashCode()) * 1000003) ^ (true != this.j ? 1237 : 1231)) * 1000003) ^ (true != this.k ? 1237 : 1231)) * 1000003) ^ this.l.hashCode()) * 1000003) ^ this.m.hashCode();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ecvw
    public final Integer i() {
        return this.d;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ecvw
    public final String j() {
        return this.e;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ecvw
    public final boolean k() {
        return this.j;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ecvw
    public final boolean l() {
        return this.c;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ecvw
    public final boolean m() {
        return this.k;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        Bundle bundle = this.m;
        ecqu ecquVar = this.l;
        ecpo ecpoVar = this.i;
        exqw exqwVar = this.f;
        ecqp ecqpVar = this.b;
        return "SurveyQuestionsContainerViewArgs{surveyPayload=" + this.a.toString() + ", answer=" + ecqpVar.toString() + ", isSubmitting=" + this.c + ", ignoreFirstQuestion=false, logoResId=" + this.d + ", triggerId=" + this.e + ", surveySession=" + exqwVar.toString() + ", startingQuestionIndex=" + this.g + ", currentItem=" + this.h + ", surveyCompletionStyle=" + ecpoVar.toString() + ", hideCloseButton=" + this.j + ", keepNextButtonForLastQuestion=" + this.k + ", surveyStyle=" + ecquVar.toString() + ", singleSelectOrdinalAnswerMappings=" + bundle.toString() + "}";
    }

    @Override // defpackage.ecvw
    public final void n() {
    }
}
