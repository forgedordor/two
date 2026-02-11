package defpackage;

import android.content.Context;
import android.content.res.Resources;
import android.net.Uri;
import android.text.TextUtils;
import android.view.View;
import com.google.android.apps.messaging.R;
import j$.util.Optional;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class acvy implements adaq {
    private final Context a;
    private final cwve b;
    private View c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public acvy(Context context, cwve cwveVar) {
        this.a = context;
        this.b = cwveVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.adaq
    public final void b(adao adaoVar, boolean z) {
        String strE = adaoVar.E();
        if (adaoVar.F() != null) {
            strE = strE + " " + adaoVar.F();
        }
        this.c.setContentDescription(strE);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.adaq
    public final void c(View view) {
        this.c = view;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:13:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x01c3  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x01c6  */
    @Override // defpackage.adaq
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void d(adan adanVar, acyx acyxVar) throws Resources.NotFoundException {
        String str;
        boolean z;
        String str2;
        String str3;
        teu teuVar;
        String str4;
        int i;
        String string;
        if (cpga.g(this.a)) {
            cwve cwveVar = this.b;
            Context context = (Context) cwveVar.a.b();
            context.getClass();
            bajh bajhVar = (bajh) cwveVar.b.b();
            bajhVar.getClass();
            Optional optional = (Optional) cwveVar.c.b();
            optional.getClass();
            teu teuVar2 = (teu) cwveVar.d.b();
            teuVar2.getClass();
            cpga cpgaVar = (cpga) cwveVar.e.b();
            cpgaVar.getClass();
            acyxVar.getClass();
            boolean zAi = acyxVar.ai();
            String strH = acyxVar.H();
            String strV = acyxVar.V();
            String strI = acyxVar.I();
            String strW = acyxVar.W();
            int i2 = acyxVar.i();
            String strK = acyxVar.K();
            String strT = acyxVar.T();
            String strL = acyxVar.L();
            String strM = acyxVar.M();
            String strF = acyxVar.F();
            long jO = acyxVar.o();
            boolean zAe = acyxVar.ae();
            String strAl = acyxVar.al("earliest_reminder_trigger_time");
            int iG = acyxVar.g();
            boolean zAd = acyxVar.ad();
            int iA = acyxVar.a();
            Uri uriQ = acyxVar.q();
            Uri uriR = acyxVar.r();
            boolean zA = tfy.a(acyxVar);
            int iK = acyxVar.k();
            String strN = acyxVar.N();
            boolean zAn = acyxVar.an();
            if (((apwp) cwveVar.f.b()).a()) {
                str = strW;
                if (acyxVar.A() == cins.j) {
                    z = true;
                }
                boolean z2 = z;
                if (acyxVar.t() != akbl.c) {
                    string = context.getString(R.string.unapproved_conversation_content_description, strK);
                } else {
                    String strReplace = zAi ? strH : strV;
                    String str5 = true != zAi ? str : strI;
                    if (strReplace != null) {
                        strReplace = strReplace.replace("\u200b", "").replace("\u200a", "");
                    }
                    boolean zB = acxp.b(zAi, i2);
                    String strA = (zB || byed.g(i2)) ? strK : bajhVar.a(strT, strT, strF);
                    if (zAn) {
                        strN.getClass();
                        str3 = "";
                        str2 = strM;
                        strA = strA + " " + chsk.a(strN);
                    } else {
                        str2 = strM;
                        str3 = "";
                    }
                    Resources resources = context.getResources();
                    if (true != zAi) {
                        uriQ = uriR;
                    }
                    int i3 = uriQ != null ? 1 : 0;
                    if (zB || !bvdi.b(iA)) {
                        teuVar = teuVar2;
                        str4 = null;
                    } else {
                        teuVar = teuVar2;
                        str4 = strK;
                    }
                    cpfy cpfyVarE = cpfz.e();
                    cpfyVarE.d(resources);
                    if (acxp.b(zAi, i2)) {
                        i = 5;
                        if (i2 != 14) {
                            if (zAi) {
                                i = 3;
                            } else if (i2 == 4 || i2 == 7 || i2 == 5 || i2 == 6 || i2 == 10 || i2 == 20) {
                                i = 4;
                            } else {
                                if (!bajh.b(i2)) {
                                    i = iG == 130 ? 2 : 1;
                                }
                                i = 0;
                            }
                        }
                    } else {
                        if (!bajh.b(i2)) {
                            if (bajh.f(zAd, zAi, i2, iK > 0)) {
                                if (iG == 130) {
                                }
                            }
                            i = 3;
                        }
                        i = 0;
                    }
                    cpfyVarE.e(i);
                    cpfyVarE.c(zB);
                    cpfyVarE.g(true);
                    cpgb cpgbVar = (cpgb) cpfyVarE;
                    cpgbVar.a = strA;
                    cpfyVarE.b(i3);
                    cpgbVar.c = str5;
                    cpgbVar.d = strReplace;
                    cpgbVar.e = ((cqjk) bajhVar.b.b()).e(jO, false, false, true).toString();
                    cpgbVar.f = ejwk.b(str4);
                    cpfyVarE.f(iK);
                    String strC = cpgaVar.c(cpfyVarE.a());
                    if (zB && zAi && bajh.b(i2)) {
                        strC = strC + " " + resources.getString(R.string.failed_message_content_description);
                    }
                    if (!zAe) {
                        strC = strC + " " + resources.getString(R.string.muted_conversation_content_description);
                    }
                    if (optional.isPresent()) {
                        czvy czvyVar = (czvy) optional.get();
                        long j = TextUtils.isEmpty(strAl) ? 0L : Long.parseLong(strAl);
                        strC = a.q(j <= 0 ? str3 : j < czvyVar.a.f().toEpochMilli() ? czvyVar.b.getString(R.string.missed_reminder) : czvyVar.b.getString(R.string.upcoming_reminder), strC, " ");
                    }
                    if (zA) {
                        strC = strC + " " + teuVar.a(strL, str2);
                    }
                    if (baui.l(i2)) {
                        strC = strC + " " + resources.getString(R.string.read_content_description);
                    }
                    if (baui.j(i2)) {
                        strC = strC + " " + resources.getString(R.string.delivered_content_description);
                    }
                    if (z2) {
                        string = strC + " " + resources.getString(R.string.upgraded_group_label);
                    } else {
                        string = strC;
                    }
                }
                ((adaj) adanVar).s = string;
            }
            str = strW;
            z = false;
            boolean z22 = z;
            if (acyxVar.t() != akbl.c) {
            }
            ((adaj) adanVar).s = string;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.adaq
    public final boolean e(adao adaoVar, adao adaoVar2) {
        return !TextUtils.equals(adaoVar.E(), adaoVar2.E());
    }

    @Override // defpackage.adaq
    public final /* synthetic */ adao a(adao adaoVar) {
        return adaoVar;
    }
}
