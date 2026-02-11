package defpackage;

import android.content.Context;
import android.content.res.Resources;
import com.google.android.apps.messaging.shared.api.messaging.recipient.ResolvedRecipient;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class ynk {
    public final Context a;
    public final aprc b;
    public final fcsu c;
    public final ardd d;
    private final cqjk e;
    private final cpga f;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ynk(Context context, cqjk cqjkVar, cpga cpgaVar, aprc aprcVar, fcsu fcsuVar, ardd arddVar) {
        context.getClass();
        cqjkVar.getClass();
        cpgaVar.getClass();
        aprcVar.getClass();
        fcsuVar.getClass();
        this.a = context;
        this.e = cqjkVar;
        this.f = cpgaVar;
        this.b = aprcVar;
        this.c = fcsuVar;
        this.d = arddVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final boolean b(ajlt ajltVar) {
        return ajltVar.d().d() == 2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static final String c(ajlt ajltVar) {
        ajmc ajmcVarD = ajltVar.d();
        if (!(ajmcVarD instanceof ajlr)) {
            return null;
        }
        ResolvedRecipient resolvedRecipientA = ((ajlr) ajmcVarD).a();
        if (resolvedRecipientA.y() == null) {
            return resolvedRecipientA.x(true);
        }
        alqj alqjVarF = resolvedRecipientA.g().F();
        String strY = resolvedRecipientA.y();
        strY.getClass();
        return alqjVarF + " " + chsk.a(strY);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:18:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:4:0x0017  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final String a(ajlt ajltVar) throws Resources.NotFoundException {
        int i;
        ajltVar.getClass();
        cpfy cpfyVarE = cpfz.e();
        cpfyVarE.d(this.a.getResources());
        int i2 = 2;
        int i3 = 0;
        if (!(ajltVar instanceof ajmy)) {
            if (b(ajltVar)) {
                ajmc ajmcVarD = ajltVar.d();
                ajmcVarD.getClass();
                if (((ajmr) ajmcVarD).a() == ajlq.ERROR) {
                    i = 0;
                } else {
                    ajmc ajmcVarD2 = ajltVar.d();
                    ajmcVarD2.getClass();
                    if (((ajmr) ajmcVarD2).a() == ajlq.SENDING) {
                        i = 4;
                    } else if (ykm.s(ajltVar)) {
                        ajmc ajmcVarD3 = ajltVar.d();
                        ajmcVarD3.getClass();
                        i = ((ajmr) ajmcVarD3).a() == ajlq.SENT ? 5 : ((ajltVar.g() instanceof amwi) && ((amwi) ajltVar.g()).e()) ? 2 : 1;
                    }
                }
            }
        }
        cpfyVarE.e(i);
        cpfyVarE.c(b(ajltVar));
        cpfyVarE.g(false);
        cpgb cpgbVar = (cpgb) cpfyVarE;
        cpgbVar.a = c(ajltVar);
        if (b(ajltVar)) {
            i2 = 1;
        } else if (c(ajltVar) != null) {
            i2 = 0;
        }
        cpgbVar.h = i2;
        amvr amvrVarG = ajltVar.g();
        if (amvrVarG instanceof amvw) {
            i3 = ((ekoe) ((amvw) amvrVarG).a()).c;
        } else if (!(amvrVarG instanceof amwf)) {
            i3 = 1;
        }
        cpfyVarE.b(i3);
        cpgbVar.b = ajltVar.g().b();
        amvr amvrVarG2 = ajltVar.g();
        String strM = null;
        cpgbVar.c = amvrVarG2 instanceof amwi ? ((amwi) amvrVarG2).d() : null;
        amvr amvrVarG3 = ajltVar.g();
        if (amvrVarG3 instanceof amvw) {
            strM = ((amvw) amvrVarG3).c();
        } else if (amvrVarG3 instanceof amwf) {
            strM = ((amwf) amvrVarG3).c();
        } else if (amvrVarG3 instanceof uil) {
            strM = ((uil) amvrVarG3).m();
        }
        cpga cpgaVar = this.f;
        cpgbVar.d = strM;
        cpgbVar.e = this.e.e(ajltVar.o().toEpochMilli(), false, true, true).toString();
        cpgbVar.g = ajltVar.r();
        String strC = cpgaVar.c(cpfyVarE.a());
        strC.getClass();
        return strC;
    }
}
