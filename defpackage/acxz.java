package defpackage;

import android.content.Context;
import android.graphics.Typeface;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.text.style.RelativeSizeSpan;
import android.view.View;
import android.widget.TextView;
import com.google.android.apps.messaging.R;
import j$.util.Objects;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class acxz implements adaq {
    public TextView a;
    public dahv b;
    private final Context c;
    private final fcsu d;
    private final fcsu e;
    private final arpr f;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public acxz(Context context, fcsu fcsuVar, fcsu fcsuVar2, arpr arprVar) {
        this.c = context;
        this.d = fcsuVar;
        this.e = fcsuVar2;
        this.f = arprVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final String f(acyx acyxVar) {
        if (((aptm) this.e.b()).a()) {
            if (g(acyxVar) && bvdi.b(acyxVar.a())) {
                return this.c.getString(R.string.unapproved_rcs_group);
            }
        } else if (acyxVar.t() == akbl.c && bvdi.b(acyxVar.a())) {
            return this.c.getString(R.string.unapproved_rcs_group);
        }
        String strK = acyxVar.K();
        if (strK == null) {
            return null;
        }
        return cssf.a(strK);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static boolean g(acyx acyxVar) {
        return acyxVar.t() == akbl.c && cdmm.d(acyxVar.s().a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.adaq
    public final void b(adao adaoVar, boolean z) {
        CharSequence charSequenceQ = adaoVar.q();
        dahv dahvVar = this.b;
        if (dahvVar != null) {
            charSequenceQ = dahvVar.a.f(this.a);
        }
        this.a.setText(charSequenceQ);
        this.a.setTypeface(adaoVar.g());
        acxr.a(this.a, adaoVar, this.f.a());
        this.a.setEllipsize(TextUtils.TruncateAt.END);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.adaq
    public final void c(View view) {
        this.a = (TextView) view.findViewById(R.id.conversation_name);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r1v10, resolved type: android.text.SpannableStringBuilder */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0036  */
    @Override // defpackage.adaq
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void d(adan adanVar, acyx acyxVar) {
        Typeface typefaceD;
        boolean zC = acxp.c(acyxVar);
        if (((aptm) this.e.b()).a()) {
            typefaceD = g(acyxVar) ? cpdu.d(this.c) : zC ? cpdu.e(this.c) : cpdu.d(this.c);
        } else if (acyxVar.t() == akbl.c) {
            typefaceD = cpdu.d(this.c);
        }
        adaj adajVar = (adaj) adanVar;
        adajVar.j = typefaceD;
        if (!acyxVar.an()) {
            adajVar.A = f(acyxVar);
            return;
        }
        String strF = f(acyxVar);
        String strN = acyxVar.N();
        strN.getClass();
        String strA = chsk.a(strN);
        if (!TextUtils.isEmpty(strA) && !TextUtils.isEmpty(strF)) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(String.valueOf(strF) + " " + strA);
            spannableStringBuilder.setSpan(new ForegroundColorSpan(eehg.d(this.c, R.attr.colorOnSurfaceVariant, "NameViewPart")), strF.length(), spannableStringBuilder.length(), 33);
            spannableStringBuilder.setSpan(new RelativeSizeSpan(0.8f), strF.length(), spannableStringBuilder.length(), 33);
            strF = spannableStringBuilder;
        }
        adajVar.A = strF;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.adaq
    public final boolean e(adao adaoVar, adao adaoVar2) {
        if (TextUtils.equals(adaoVar2.k().K(), adaoVar.k().K()) && Objects.equals(adaoVar2.g(), adaoVar.g()) && TextUtils.equals(adaoVar2.k().N(), adaoVar.k().N()) && TextUtils.equals(adaoVar2.k().L(), adaoVar.k().L())) {
            return (this.f.a() && adaoVar.b() != adaoVar2.b()) || !TextUtils.equals(adaoVar2.k().M(), adaoVar.k().M());
        }
        return true;
    }

    @Override // defpackage.adaq
    public final /* synthetic */ adao a(adao adaoVar) {
        return adaoVar;
    }
}
