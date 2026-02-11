package defpackage;

import android.content.Context;
import android.content.res.Resources;
import com.google.android.apps.messaging.R;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class cvxz implements cvxp {
    private final Context a;
    private final boolean b;
    private final boolean c;
    private final elwp d;
    private final ekgp e;
    private final aoer f;
    private final boolean g;
    private final ekgb h;
    private final String i;
    private final String j;
    private final String k;
    private final String l;
    private final String m;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cvxz(Context context, boolean z, boolean z2, elwp elwpVar, ekgp ekgpVar, aoer aoerVar, boolean z3, ekgb ekgbVar) throws Resources.NotFoundException {
        this.a = context;
        this.b = z;
        this.c = z2;
        this.d = elwpVar;
        this.e = ekgpVar;
        this.f = aoerVar;
        this.g = z3;
        this.h = ekgbVar;
        String string = context.getString(R.string.more_about_rcs_chats);
        string.getClass();
        this.i = string;
        String string2 = context.getString(R.string.encryption_status_details_off, string);
        string2.getClass();
        this.j = string2;
        String string3 = context.getString(R.string.encryption_status_details_send_only_xms, string);
        string3.getClass();
        this.k = string3;
        String string4 = context.getString(R.string.encryption_status_details_off, string);
        string4.getClass();
        this.l = string4;
        String string5 = context.getResources().getString(R.string.encryption_status_details_on_default_v3, string);
        string5.getClass();
        this.m = string5;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r0v11, resolved type: E */
    /* JADX DEBUG: Multi-variable search result rejected for r0v5, resolved type: E */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00ea  */
    @Override // defpackage.cvxp
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final cvxw a() {
        String string;
        elwp elwpVar;
        boolean z = this.c;
        int i = (!z || !this.b || (elwpVar = this.d) == elwp.SEND_MODE_XMS || elwpVar == elwp.SEND_MODE_XMS_LATCH) ? 2 : 1;
        if (this.b) {
            elwp elwpVar2 = this.d;
            if (elwpVar2 == elwp.SEND_MODE_XMS) {
                string = this.k;
            } else if (elwpVar2 == elwp.SEND_MODE_XMS_LATCH) {
                string = this.l;
            } else if (z && this.e.size() == 1) {
                aoer aoerVar = this.f;
                if (aoerVar != null) {
                    String strR = aoerVar.r();
                    if (apsd.a()) {
                        string = this.a.getString(R.string.encryption_status_details_on_1on1_v4, cssf.c(strR), this.i);
                        string.getClass();
                    } else {
                        string = this.a.getString(R.string.encryption_status_details_on_1on1_v3, cssf.c(strR), this.i);
                        string.getClass();
                    }
                } else if (apsd.a()) {
                    string = this.a.getString(R.string.encryption_status_details_on_1on1_fallback_v4, this.i);
                    string.getClass();
                } else {
                    string = this.a.getString(R.string.encryption_status_details_on_1on1_fallback_v3, this.i);
                    string.getClass();
                }
            } else if (z && this.e.size() != 1) {
                string = this.m;
            } else if (this.g) {
                ekgb ekgbVar = this.h;
                string = ekgbVar.size() == 1 ? this.a.getString(R.string.encryption_status_user, (String) ekgbVar.get(0), this.i) : null;
            } else {
                ekgb ekgbVar2 = this.h;
                int size = ekgbVar2.size();
                if (size == 0) {
                    string = this.a.getString(R.string.encryption_status_self, this.i);
                } else if (size == 1) {
                    string = this.a.getString(R.string.encryption_status_self_and_other_user, (String) ekgbVar2.get(0), this.i);
                }
            }
        } else {
            string = this.j;
        }
        return new cvxw(i, string);
    }
}
