package defpackage;

import android.content.Context;
import com.google.android.apps.messaging.R;
import com.google.android.apps.messaging.shared.api.messaging.conversation.ConversationId;
import com.google.android.apps.messaging.shared.api.messaging.conversation.penpal.PenpalBotConversationId;
import java.util.Objects;

/* compiled from: PG */
/* loaded from: classes2.dex */
final class vzh extends fcyz implements fdax {
    /* synthetic */ Object a;
    /* synthetic */ Object b;
    /* synthetic */ Object c;
    /* synthetic */ boolean d;
    /* synthetic */ boolean e;
    final /* synthetic */ vzk f;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vzh(vzk vzkVar, fcxy fcxyVar) {
        super(6, fcxyVar);
        this.f = vzkVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdax
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6) {
        boolean zBooleanValue = ((Boolean) obj4).booleanValue();
        boolean zBooleanValue2 = ((Boolean) obj5).booleanValue();
        vzh vzhVar = new vzh(this.f, (fcxy) obj6);
        vzhVar.a = (vwu) obj;
        vzhVar.b = (ajlj) obj2;
        vzhVar.c = (vzv) obj3;
        vzhVar.d = zBooleanValue;
        vzhVar.e = zBooleanValue2;
        return vzhVar.b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:10:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00fb  */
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
        int i3 = R.string.compose_bar_text_hint_enter_xms;
        if (z5) {
            boolean zB = ajlg.b(i);
            waa waaVarA = ((vzu) obj3).a();
            boolean z8 = obj3 instanceof vzs;
            if (!z8) {
                vzk vzkVar = this.f;
                fcsu fcsuVar = vzkVar.h;
                Object objB = fcsuVar.b();
                objB.getClass();
                if (((CharSequence) objB).length() > 0) {
                    Object objB2 = fcsuVar.b();
                    String string4 = vzkVar.b.getString(R.string.compose_bar_text_inspiring_hint_xms);
                    Objects.toString(objB2);
                    string3 = String.valueOf(objB2).concat(String.valueOf(string4));
                } else {
                    vzk vzkVar2 = this.f;
                    if (true == z8) {
                        i3 = R.string.compose_bar_text_hint_enter_mass_sms;
                    }
                    string3 = vzkVar2.b.getString(i3);
                    string3.getClass();
                }
            }
            return new vxe(waaVarA, zB, z, i2, ajnaVar, z8, string3);
        }
        if (obj3 instanceof vzr) {
            waa waaVar = ((vzr) obj3).a;
            boolean zB2 = ajlg.b(i);
            String string5 = this.f.b.getString(R.string.compose_bar_text_hint_enter_satellite_with_char_limit, new Long(j));
            string5.getClass();
            return new vxc(waaVar, zB2, z, i2, ajnaVar, string5);
        }
        if (fdbq.f(obj3, vzp.a)) {
            boolean zB3 = ajlg.b(i);
            if (!z6) {
                vzk vzkVar3 = this.f;
                fcsu fcsuVar2 = vzkVar3.h;
                Object objB3 = fcsuVar2.b();
                objB3.getClass();
                if (((CharSequence) objB3).length() > 0) {
                    Object objB4 = fcsuVar2.b();
                    String string6 = vzkVar3.b.getString(R.string.compose_bar_text_inspiring_hint_xms);
                    Objects.toString(objB4);
                    string2 = String.valueOf(objB4).concat(String.valueOf(string6));
                } else {
                    vzk vzkVar4 = this.f;
                    if (z6) {
                        i3 = R.string.compose_bar_text_hint_add_text;
                    }
                    string2 = vzkVar4.b.getString(i3);
                    string2.getClass();
                }
            }
            return new vwy(zB3, z, i2, ajnaVar, z6, string2);
        }
        int i4 = R.string.compose_bar_text_hint_add_text;
        if (!fdbq.f(obj3, vzq.a)) {
            throw new fctg();
        }
        boolean zB4 = ajlg.b(i);
        vzk vzkVar5 = this.f;
        if (z7) {
            string = vzkVar5.b.getString(R.string.compose_bar_text_hint_enter_xms);
        } else {
            fcsu fcsuVar3 = vzkVar5.h;
            Object objB5 = fcsuVar3.b();
            objB5.getClass();
            if (((CharSequence) objB5).length() > 0) {
                Object objB6 = fcsuVar3.b();
                String string7 = vzkVar5.b.getString(R.string.compose_bar_text_inspiring_hint_rcs);
                Objects.toString(objB6);
                string = String.valueOf(objB6).concat(String.valueOf(string7));
            } else {
                Context context = vzkVar5.b;
                if (!z6) {
                    i4 = R.string.compose_bar_text_hint_enter_rcs;
                }
                string = context.getString(i4);
            }
        }
        String str = string;
        ConversationId conversationId = vzkVar5.c;
        str.getClass();
        return new vxa(zB4, z, i2, ajnaVar, z6, (ajlj) obj2, conversationId instanceof PenpalBotConversationId, str, z2, z3, z4);
    }
}
