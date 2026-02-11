package defpackage;

import com.google.android.apps.messaging.R;
import java.util.Objects;

/* compiled from: PG */
/* loaded from: classes2.dex */
final class vzi extends fcyz implements fday {
    /* synthetic */ Object a;
    /* synthetic */ Object b;
    /* synthetic */ Object c;
    /* synthetic */ boolean d;
    /* synthetic */ boolean e;
    /* synthetic */ boolean f;
    final /* synthetic */ vzk g;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vzi(vzk vzkVar, fcxy fcxyVar) {
        super(7, fcxyVar);
        this.g = vzkVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0100  */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        String string;
        String string2;
        String string3;
        fctl.b(obj);
        vwu vwuVar = (vwu) this.a;
        int i = vwuVar.h;
        boolean z = vwuVar.a;
        int i2 = vwuVar.b;
        ajna ajnaVar = vwuVar.c;
        long j = vwuVar.d;
        boolean z2 = vwuVar.e;
        boolean z3 = vwuVar.f;
        boolean z4 = vwuVar.g;
        Object obj2 = this.b;
        Object obj3 = this.c;
        boolean z5 = obj3 instanceof vzu;
        boolean z6 = this.d;
        boolean z7 = this.e;
        boolean z8 = this.f;
        int i3 = R.string.compose_bar_text_hint_enter_xms;
        if (z5) {
            boolean zB = ajlg.b(i);
            waa waaVarA = ((vzu) obj3).a();
            boolean z9 = obj3 instanceof vzs;
            if (!z9) {
                vzk vzkVar = this.g;
                fcsu fcsuVar = vzkVar.h;
                Object objB = fcsuVar.b();
                objB.getClass();
                if (((CharSequence) objB).length() > 0) {
                    Object objB2 = fcsuVar.b();
                    String string4 = vzkVar.b.getString(R.string.compose_bar_text_inspiring_hint_xms);
                    Objects.toString(objB2);
                    string3 = String.valueOf(objB2).concat(String.valueOf(string4));
                } else {
                    vzk vzkVar2 = this.g;
                    if (true == z9) {
                        i3 = R.string.compose_bar_text_hint_enter_mass_sms;
                    }
                    string3 = vzkVar2.b.getString(i3);
                    string3.getClass();
                }
            }
            return new vxe(waaVarA, zB, z, i2, ajnaVar, z9, string3);
        }
        if (obj3 instanceof vzr) {
            waa waaVar = ((vzr) obj3).a;
            boolean zB2 = ajlg.b(i);
            String string5 = this.g.b.getString(R.string.compose_bar_text_hint_enter_satellite_with_char_limit, new Long(j));
            string5.getClass();
            return new vxc(waaVar, zB2, z, i2, ajnaVar, string5);
        }
        if (fdbq.f(obj3, vzp.a)) {
            boolean zB3 = ajlg.b(i);
            if (!z6) {
                vzk vzkVar3 = this.g;
                fcsu fcsuVar2 = vzkVar3.h;
                Object objB3 = fcsuVar2.b();
                objB3.getClass();
                if (((CharSequence) objB3).length() > 0) {
                    Object objB4 = fcsuVar2.b();
                    String string6 = vzkVar3.b.getString(R.string.compose_bar_text_inspiring_hint_xms);
                    Objects.toString(objB4);
                    string2 = String.valueOf(objB4).concat(String.valueOf(string6));
                } else {
                    vzk vzkVar4 = this.g;
                    if (z6) {
                        i3 = R.string.compose_bar_text_hint_add_text;
                    }
                    string2 = vzkVar4.b.getString(i3);
                    string2.getClass();
                }
            }
            return new vwy(zB3, z, i2, ajnaVar, z6, string2);
        }
        if (!fdbq.f(obj3, vzq.a)) {
            throw new fctg();
        }
        boolean zB4 = ajlg.b(i);
        if (z8) {
            string = this.g.b.getString(R.string.compose_bar_text_hint_enter_xms);
        } else {
            vzk vzkVar5 = this.g;
            fcsu fcsuVar3 = vzkVar5.h;
            Object objB5 = fcsuVar3.b();
            objB5.getClass();
            if (((CharSequence) objB5).length() > 0) {
                Object objB6 = fcsuVar3.b();
                String string7 = vzkVar5.b.getString(R.string.compose_bar_text_inspiring_hint_rcs);
                Objects.toString(objB6);
                string = String.valueOf(objB6).concat(String.valueOf(string7));
            } else {
                string = vzkVar5.b.getString(z6 ? R.string.compose_bar_text_hint_add_text : R.string.compose_bar_text_hint_enter_rcs);
            }
        }
        string.getClass();
        return new vxa(zB4, z, i2, ajnaVar, z6, (ajlj) obj2, z7, string, z2, z3, z4);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fday
    public final /* bridge */ /* synthetic */ Object h(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7) {
        boolean zBooleanValue = ((Boolean) obj4).booleanValue();
        boolean zBooleanValue2 = ((Boolean) obj5).booleanValue();
        boolean zBooleanValue3 = ((Boolean) obj6).booleanValue();
        vzi vziVar = new vzi(this.g, (fcxy) obj7);
        vziVar.a = (vwu) obj;
        vziVar.b = (ajlj) obj2;
        vziVar.c = (vzv) obj3;
        vziVar.d = zBooleanValue;
        vziVar.e = zBooleanValue2;
        vziVar.f = zBooleanValue3;
        return vziVar.b(fctx.a);
    }
}
