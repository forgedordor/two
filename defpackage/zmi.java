package defpackage;

import android.content.Context;
import com.google.android.apps.messaging.R;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class zmi implements fdpm {
    final /* synthetic */ fdpm a;
    final /* synthetic */ zmc b;
    final /* synthetic */ zmo c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public zmi(fdpm fdpmVar, zmc zmcVar, zmo zmoVar) {
        this.a = fdpmVar;
        this.b = zmcVar;
        this.c = zmoVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.fdpm
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object fO(Object obj, fcxy fcxyVar) throws Throwable {
        zmh zmhVar;
        if (fcxyVar instanceof zmh) {
            zmhVar = (zmh) fcxyVar;
            int i = zmhVar.b;
            if ((i & Integer.MIN_VALUE) != 0) {
                zmhVar.b = i - Integer.MIN_VALUE;
            } else {
                zmhVar = new zmh(this, fcxyVar);
            }
        }
        Object obj2 = zmhVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = zmhVar.b;
        if (i2 == 0) {
            fctl.b(obj2);
            fdpm fdpmVar = this.a;
            aoer aoerVar = (aoer) obj;
            zmc zmcVar = this.b;
            zmo zmoVar = this.c;
            int iA = zmcVar.b.a() - 1;
            cwuj cwujVar = zmoVar.a;
            cwui cwuiVarA = null;
            if (iA == 1) {
                Context context = cwujVar.a;
                String string = context.getString(R.string.suggestion_shortcut_search_title);
                string.getClass();
                String string2 = context.getString(R.string.suggestion_shortcut_star_toolstone, string);
                string2.getClass();
                cwuiVarA = cwuj.a(cwujVar, string2, string, null, 508);
            } else if (iA == 2) {
                Context context2 = cwujVar.a;
                String string3 = context2.getString(R.string.satellite_messaging_toolstone_link);
                string3.getClass();
                String string4 = context2.getString(R.string.satellite_messaging_toolstone_text, string3);
                string4.getClass();
                cwuiVarA = cwuj.a(cwujVar, string4, string3, Integer.valueOf(R.drawable.gs_android_satellite_vd_theme_24), 496);
            } else if (iA == 4) {
                Context context3 = cwujVar.a;
                String string5 = context3.getString(R.string.spatula_toolstone_resources_link_string);
                string5.getClass();
                String string6 = context3.getString(R.string.spatula_toolstone_main_string, string5);
                string6.getClass();
                cwuiVarA = cwuj.a(cwujVar, string6, string5, null, 508);
            }
            zmb zmbVar = new zmb(zmcVar.a, cwuiVarA, new zmk(zmoVar, zmcVar), new zml(zmoVar, zmcVar, aoerVar));
            zmhVar.b = 1;
            if (fdpmVar.fO(zmbVar, zmhVar) == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(obj2);
        }
        return fctx.a;
    }
}
