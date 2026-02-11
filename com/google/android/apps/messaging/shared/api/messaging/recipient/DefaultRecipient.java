/* Decompiled by CFR (replacing failed JADX output) */

/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.net.Uri
 *  android.os.Bundle
 *  android.os.Parcel
 *  android.os.Parcelable
 *  android.os.Parcelable$Creator
 *  android.provider.ContactsContract$Contacts
 *  android.text.TextUtils
 */
package com.google.android.apps.messaging.shared.api.messaging.recipient;

import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.provider.ContactsContract;
import android.text.TextUtils;
import com.google.android.apps.messaging.shared.api.messaging.recipient.Recipient;
import com.google.android.apps.messaging.shared.api.messaging.recipient.ResolvedRecipient;
import com.google.android.apps.messaging.shared.datamodel.data.common.ParticipantColor;
import com.google.android.apps.messaging.shared.datamodel.databasegen.tabledefinitions.ParticipantsTable;
import com.google.android.apps.messaging.shared.datamodel.databasegen.tabledefinitions.ProfilesTable;
import j$.time.Instant;
import j$.util.Optional;

public final class DefaultRecipient
implements ResolvedRecipient,
anug {
    public static final Parcelable.Creator<Recipient> CREATOR;
    public static final ekrg a;
    public final ParticipantsTable.BindData b;
    public final alqm c;
    public final fcsu d;
    private ProfilesTable.BindData e;
    private bncf f;
    private final anue g;
    private final Context h;
    private final eosc i;
    private final fcsu j;
    private final fcsu k;
    private final fcsu l;
    private final ejxr m;
    private final fcsu n;
    private final fcsu o;
    private final ejxr p;
    private final ejxr q;
    private final fcsu r;
    private final fcsu s;
    private final fcsu t;
    private final fcsu u;
    private final anvu v;

    static {
        a = ekrg.c("com/google/android/apps/messaging/shared/api/messaging/recipient/DefaultRecipient");
        CREATOR = new anqq();
    }

    public DefaultRecipient(Context context, eosc eosc2, fcsu<cqiz> fcsu2, fcsu<axjf> fcsu3, fcsu<anyt> fcsu4, fcsu<anwg> fcsu5, fcsu<anyx> fcsu6, fcsu<aobq> fcsu7, fcsu<aobt> fcsu8, fcsu<anzh> fcsu9, fcsu<chot> fcsu10, fcsu<choz> fcsu11, anvv anvv2, fcsu<anvh> fcsu12, fcsu<awjh> fcsu13, fcsu<crmx> fcsu14, ParticipantsTable.BindData bindData, alqm alqm2) {
        this.h = context;
        this.i = eosc2;
        this.j = fcsu2;
        this.k = fcsu3;
        this.l = fcsu4;
        this.u = fcsu14;
        this.m = ejxx.a(new anqp(fcsu5, alqm2));
        this.n = fcsu6;
        this.o = fcsu7;
        this.p = ejxx.a(new anqf(fcsu8, bindData));
        this.q = ejxx.a(new anqg(fcsu9, bindData));
        if (bindData.aF("profiles_table_join_tag")) {
            this.e = (ProfilesTable.BindData)bindData.ax("profiles_table_join_tag", ProfilesTable.BindData.class);
        }
        if (bindData.aF("contacts_table_join_tag")) {
            this.f = (bncf)bindData.aw("contacts_table_join_tag", bncf.class);
        }
        ejwl.a(bbdl.k(bindData) ^ true);
        this.b = bindData;
        this.g = new anue(bindData.R());
        this.c = alqm2;
        this.r = fcsu10;
        this.s = fcsu11;
        this.t = fcsu12;
        this.v = anvv2.a(bindData, this.f, this.e);
        this.d = fcsu13;
    }

    public DefaultRecipient(Context context, eosc eosc2, fcsu<cqiz> fcsu2, fcsu<axjf> fcsu3, fcsu<anyt> fcsu4, fcsu<anwg> fcsu5, fcsu<anyx> fcsu6, fcsu<aobq> fcsu7, fcsu<aobt> fcsu8, fcsu<anzh> fcsu9, fcsu<chot> fcsu10, fcsu<choz> fcsu11, anvv anvv2, fcsu<anvh> fcsu12, fcsu<awjh> fcsu13, fcsu<crmx> fcsu14, ParticipantsTable.BindData bindData, ProfilesTable.BindData bindData2, alqm alqm2) {
        this.h = context;
        this.i = eosc2;
        this.j = fcsu2;
        this.k = fcsu3;
        this.l = fcsu4;
        this.u = fcsu14;
        this.m = ejxx.a(new anqi(fcsu5, alqm2));
        this.n = fcsu6;
        this.o = fcsu7;
        this.p = ejxx.a(new anqj(fcsu8, bindData));
        this.q = ejxx.a(new anqk(fcsu9, bindData));
        this.e = bindData.aF("profiles_table_join_tag") ? (ProfilesTable.BindData)bindData.ax("profiles_table_join_tag", ProfilesTable.BindData.class) : bindData2;
        if (bindData.aF("contacts_table_join_tag")) {
            this.f = (bncf)bindData.aw("contacts_table_join_tag", bncf.class);
        }
        ejwl.a(bbdl.k(bindData) ^ true);
        this.b = bindData;
        this.r = fcsu10;
        this.s = fcsu11;
        this.g = new anue(bindData.R());
        this.c = alqm2;
        this.t = fcsu12;
        this.v = anvv2.a(bindData, this.f, bindData2);
        this.d = fcsu13;
    }

    public DefaultRecipient(Context context, eosc eosc2, fcsu<cqiz> fcsu2, fcsu<axjf> fcsu3, fcsu<anyt> fcsu4, fcsu<anwg> fcsu5, fcsu<anyx> fcsu6, fcsu<aobq> fcsu7, fcsu<aobt> fcsu8, fcsu<anzh> fcsu9, fcsu<chot> fcsu10, fcsu<choz> fcsu11, anvv anvv2, fcsu<anvh> fcsu12, fcsu<awjh> fcsu13, fcsu<crmx> fcsu14, ParticipantsTable.BindData bindData, ProfilesTable.BindData bindData2, bncf bncf2, alqm alqm2) {
        this.h = context;
        this.i = eosc2;
        this.j = fcsu2;
        this.k = fcsu3;
        this.l = fcsu4;
        this.u = fcsu14;
        this.m = ejxx.a(new anql(fcsu5, alqm2));
        this.n = fcsu6;
        this.o = fcsu7;
        this.p = ejxx.a(new anqm(fcsu8, bindData));
        this.q = ejxx.a(new anqn(fcsu9, bindData));
        this.e = bindData.aF("profiles_table_join_tag") ? (ProfilesTable.BindData)bindData.ax("profiles_table_join_tag", ProfilesTable.BindData.class) : bindData2;
        this.f = bncf2;
        ejwl.a(bbdl.k(bindData) ^ true);
        this.b = bindData;
        this.r = fcsu10;
        this.s = fcsu11;
        this.g = new anue(bindData.R());
        this.c = alqm2;
        this.t = fcsu12;
        this.v = anvv2.a(bindData, bncf2, bindData2);
        this.d = fcsu13;
    }

    @Override
    public final boolean A() {
        return this.b.S() != null;
    }

    @Override
    public final boolean B() {
        if (((Boolean)((cczi)crvx.c.get()).e()).booleanValue() && this.D()) {
            return true;
        }
        if (((Boolean)((cczi)crvx.b.get()).e()).booleanValue()) {
            alqm alqm2 = this.c;
            if (!alqm2.s()) {
                return alqm2.C();
            }
            return true;
        }
        return false;
    }

    @Override
    public final boolean C() {
        return bbbd.m(this.b);
    }

    @Override
    public final boolean D() {
        return this.b.p() == 1;
    }

    @Override
    public final anpj E(int n) {
        Object object = (anyt)this.l.b();
        cqtp cqtp2 = (cqtp)((anyt)object).a.b();
        cqtp2.getClass();
        eosc eosc2 = (eosc)((anyt)object).b.b();
        eosc2.getClass();
        eosc eosc3 = (eosc)((anyt)object).c.b();
        eosc3.getClass();
        awlc awlc2 = (awlc)((anyt)object).d.b();
        awlc2.getClass();
        awhr awhr2 = (awhr)((anyt)object).e.b();
        awhr2.getClass();
        object = (awhr)((anyt)object).f.b();
        object.getClass();
        alqm alqm2 = this.c;
        alqm2.getClass();
        if (n != 0) {
            return new anys(cqtp2, eosc2, eosc3, awlc2, awhr2, (awhr)object, alqm2, n);
        }
        throw null;
    }

    @Override
    public final anue F() {
        return this.g;
    }

    @Override
    public final anvw G() {
        cpbl cpbl2 = cpbl.b;
        anvu anvu2 = this.v;
        return new anvw(anvu2.a(this, cpbl2), anvu2.a(this, cpbl.a), anvu2.b());
    }

    @Override
    public final anzg H() {
        return (anzg)this.q.get();
    }

    @Override
    public final aobs I() {
        return (aobs)this.p.get();
    }

    @Override
    public final ParticipantColor J() {
        return bbax.a(this.b);
    }

    @Override
    public final eiju K() {
        return this.E(2).b().h(new anqe(this), this.i);
    }

    @Override
    public final long a() {
        return this.b.u();
    }

    @Override
    @Deprecated
    public final Uri b() {
        return ((axjf)this.k.b()).a(this.b);
    }

    @Override
    public final Uri c(cpbl cpbl2) {
        return this.v.a(this, cpbl2);
    }

    @Override
    public final Uri d() {
        bncf bncf2 = this.f;
        if (bncf2 != null) {
            bncf2.aA(8, "thumbnail");
            return bncf2.i;
        }
        return this.b.w();
    }

    public final int describeContents() {
        return 0;
    }

    @Override
    public final Uri e() {
        ParticipantsTable.BindData bindData = this.b;
        if (bindData.S() != null) {
            return ContactsContract.Contacts.getLookupUri((long)bindData.u(), (String)bindData.S());
        }
        return null;
    }

    public final boolean equals(Object object) {
        if (this == object) {
            return true;
        }
        if (!(object instanceof DefaultRecipient)) {
            return false;
        }
        object = (DefaultRecipient)object;
        return ((Object)this.c).equals(((DefaultRecipient)object).c);
    }

    @Override
    public final qxf f() {
        cqiz cqiz2 = (cqiz)this.j.b();
        String string = this.x(true);
        alqm alqm2 = this.c;
        String string2 = alqm2.F().a;
        ParticipantsTable.BindData bindData = this.b;
        return cqiz2.l(string, alqm2, 2, string2, bindData.u(), bindData.S(), bindData.v(), bindData.u(), bindData.x(), true);
    }

    @Override
    public final alqm g() {
        return this.c;
    }

    @Override
    public final alwm h() {
        return this.b.y();
    }

    public final int hashCode() {
        return ((Object)this.c).hashCode();
    }

    @Override
    public final anpj i() {
        return (anpj)this.m.get();
    }

    @Override
    public final antq j() {
        Object object;
        Object object2;
        Object object3 = this.e;
        Object var8_2 = null;
        if (object3 == null) {
            return null;
        }
        Object object4 = (chot)this.r.b();
        ProfilesTable.BindData bindData = this.e;
        bindData.getClass();
        alqm alqm2 = this.c;
        alqm2.getClass();
        fcsu fcsu2 = ((chot)object4).a;
        cqsx cqsx2 = (cqsx)((chot)object4).b.b();
        cqsx2.getClass();
        fcyh fcyh2 = (fcyh)((chot)object4).c.b();
        fcyh2.getClass();
        object3 = (Long)((chot)object4).d.b();
        object3.getClass();
        object4 = ((chot)object4).e;
        long l = (Long)object3;
        object3 = (Long)object4.b();
        object3.getClass();
        long l2 = (Long)object3;
        object4 = bindData.v();
        Object object5 = "";
        object3 = object4;
        if (object4 == null) {
            object3 = "";
        }
        object4 = object2 = bindData.w();
        if (object2 == null) {
            object4 = "";
        }
        object2 = object = bindData.x();
        if (object == null) {
            object2 = "";
        }
        object = (chpd)chpe.a.createBuilder();
        object.getClass();
        chpf.b((String)object3, (chpd)object);
        chpf.c((String)object4, (chpd)object);
        chpf.d((String)object2, (chpd)object);
        object2 = chpq.c;
        chpf.e((chpq)object2, (chpd)object);
        object4 = chpa.a(chpf.a((chpd)object));
        object = (chpg)chph.a.createBuilder();
        object.getClass();
        Uri uri = bindData.q();
        object3 = object5;
        if (uri != null && (object3 = uri.toString()) == null) {
            object3 = object5;
        }
        chpi.c((String)object3, (chpg)object);
        chpi.b((chpq)object2, (chpg)object);
        object2 = chpa.b(chpi.a((chpg)object));
        object5 = bindData.B();
        object3 = var8_2;
        if (object5 != null) {
            object5 = fdgn.h((String)object5);
            object3 = var8_2;
            if (object5 != null) {
                object3 = Instant.ofEpochMilli(((Number)object5).longValue());
            }
        }
        return new chos((chpb)object4, (chpc)object2, (Instant)object3, false, false, fctd.a(new chop(alqm2)), fcsu2, cqsx2, fcyh2, l, l2);
    }

    @Override
    public final antr k() {
        Object object;
        boolean bl;
        Object var7_10;
        boolean bl2;
        Optional optional;
        fcsu fcsu2;
        fdjx fdjx2;
        Optional optional2;
        eosc eosc2;
        Object object2;
        Object object3;
        Object object4;
        block9: {
            block8: {
                object4 = (choz)this.s.b();
                object3 = ((choz)object4).a;
                object2 = this.e;
                eosc2 = (eosc)object3.b();
                eosc2.getClass();
                optional2 = (Optional)((choz)object4).b.b();
                optional2.getClass();
                fdjx2 = (fdjx)((choz)object4).c.b();
                fdjx2.getClass();
                fcsu2 = ((choz)object4).d;
                optional = (Optional)((choz)object4).e.b();
                optional.getClass();
                bl2 = false;
                var7_10 = null;
                if (object2 != null) {
                    bl = ((ProfilesTable.BindData)object2).v() != null || ((ProfilesTable.BindData)object2).w() != null || ((ProfilesTable.BindData)object2).x() != null;
                    object3 = object2;
                } else {
                    bl = false;
                    object3 = null;
                }
                object4 = object3 != null ? ((ProfilesTable.BindData)object3).w() : null;
                object = object3 != null ? ((ProfilesTable.BindData)object3).x() : null;
                object3 = object3 != null ? ((ProfilesTable.BindData)object3).v() : null;
                object = new chpb((String)object4, (String)object, (String)object3, null, bl, 8);
                if (object2 == null || (object4 = ((ProfilesTable.BindData)object2).q()) == null) break block8;
                object4 = object3 = object4.toString();
                if (object3 != null) break block9;
            }
            object4 = choy.a;
        }
        object3 = Uri.parse((String)object4);
        bl = bl2;
        if (object4.length() > 0) {
            bl = true;
        }
        object3 = new chpc((Uri)object3, null, bl, 2);
        if (object2 != null) {
            object4 = ((ProfilesTable.BindData)object2).y();
        } else {
            object4 = null;
            object2 = var7_10;
        }
        object2 = new choy((chpb)object, (chpc)object3, (String)object4, this, (ProfilesTable.BindData)object2, eosc2, optional2, fdjx2, fcsu2, optional);
        return object2;
    }

    @Override
    public final anuc l() {
        return (anuc)ejwg.c(this.b.z(), anuc.a);
    }

    /*
     * Unable to fully structure code
     */
    @Override
    public final aobr m() {
        var6_1 = (aobq)this.o.b();
        var2_2 = this.b.t();
        var5_3 = false;
        var1_4 = var2_2;
        if (var2_2 == 8) ** GOTO lbl13
        var1_4 = var2_2;
        if (var2_2 == 10) ** GOTO lbl13
        if (var2_2 != 4) {
            var3_5 = false;
            var1_4 = var2_2;
        } else {
            var1_4 = 4;
lbl13:
            // 3 sources

            var3_5 = true;
        }
        var4_6 = var1_4 == 7 || var1_4 == 11 || var1_4 == 12 || var1_4 == 9 || var1_4 == 4 || var1_4 == 5 || var1_4 == 8 || var1_4 == 10 || var1_4 == 3;
        if (var1_4 == 12) {
            var5_3 = true;
        }
        return new aobo(var4_6, var3_5, var5_3, var1_4);
    }

    @Override
    public final ParticipantsTable.BindData n() {
        return this.b;
    }

    @Override
    public final chpm o() {
        chpm chpm2 = this.v.a.E();
        chpm2.getClass();
        return chpm2;
    }

    @Override
    public final chpq p() {
        return this.v.b();
    }

    @Override
    public final chpq q() {
        return this.b.F();
    }

    @Override
    public final eiju r() {
        String string;
        Object object = this.c;
        Optional optional = object.e();
        if (optional.isEmpty()) {
            object = a.h();
            object.X(eksq.a, "BugleRecipients");
            ((ekrd)((ekrd)object).h("com/google/android/apps/messaging/shared/api/messaging/recipient/DefaultRecipient", "getDestinationToken", 410, "DefaultRecipient.java")).q("No RCS identifier available, returning dummy destination token.");
            return eijx.e(awjl.a);
        }
        if (this.D()) {
            return ((awjh)this.d.b()).a((aubq)optional.get());
        }
        crmx crmx2 = (crmx)this.u.b();
        if (crmx2.M(string = object.j())) {
            crmw crmw2 = crmx2.b(string, "");
            object = crmw2;
            if (crmw2 == null) {
                object = crmx2.a(string, "");
                crmx2.D(string, "", (crmw)object);
            }
            if (((crmw)object).b()) {
                return ((awjh)this.d.b()).a((aubq)optional.get());
            }
        }
        return this.E(2).b().i(new anqh(this, optional), this.i);
    }

    @Override
    public final eiju s() {
        return ((anvh)this.t.b()).a(this.c).h(new anqo(), this.i);
    }

    @Override
    public final eiju t() {
        return ((anyx)this.n.b()).a(this.c);
    }

    @Override
    public final ekgb u() {
        Object object = null;
        fcww<anvw> fcww2 = new fcww<anvw>(null);
        anvu anvu2 = this.v;
        Object object2 = anvu2.c;
        if (object2 != null) {
            object = ((ProfilesTable.BindData)object2).q();
        }
        if (object != null) {
            object2 = chpq.c;
            fcww2.add(new anvw(anvu2.c(this, (Uri)object), (Uri)object, (chpq)object2));
        }
        if ((object = anvu2.b) != null && (object2 = ((bncf)object).k()) != null) {
            object = chpq.b;
            fcww2.add(new anvw(anvu2.c(this, (Uri)object2), this.d(), (chpq)object));
        }
        if (fcww2.isEmpty()) {
            fcww2.add(new anvw(this.c(cpbl.b), this.c(cpbl.a), chpq.a));
        }
        return ekfv.a(fcva.a(fcww2));
    }

    @Override
    public final String v() {
        return this.b.P();
    }

    @Override
    public final String w() {
        return this.b.Q();
    }

    public final void writeToParcel(Parcel parcel, int n2) {
        Bundle bundle = new Bundle();
        bundle.putParcelable("participant", (Parcelable)this.b);
        bundle.putParcelable("identity", (Parcelable)alre.d(this.c));
        bundle.putParcelable("profile", (Parcelable)this.e);
        parcel.writeBundle(bundle);
    }

    @Override
    public final String x(boolean bl) {
        String string;
        ParticipantsTable.BindData bindData;
        block10: {
            block8: {
                block11: {
                    String string2;
                    block9: {
                        block7: {
                            bindData = this.b;
                            string = bindData.Q();
                            string2 = bindData.P();
                            if (!bl) break block7;
                            if (!TextUtils.isEmpty((CharSequence)string)) break block8;
                            if (!TextUtils.isEmpty((CharSequence)string2)) break block9;
                            break block10;
                        }
                        if (TextUtils.isEmpty((CharSequence)string2)) break block11;
                    }
                    return string2;
                }
                if (TextUtils.isEmpty((CharSequence)string)) break block10;
            }
            return string;
        }
        string = bindData.O();
        if (!TextUtils.isEmpty((CharSequence)string)) {
            return string;
        }
        return this.h.getResources().getString(2132088741);
    }

    @Override
    public final String y() {
        dqpd dqpd2 = this.b;
        String string = ((ParticipantsTable.BindData)dqpd2).Q();
        if (TextUtils.isEmpty((CharSequence)((ParticipantsTable.BindData)dqpd2).P()) && TextUtils.isEmpty((CharSequence)string) && (dqpd2 = this.e) != null) {
            return ((ProfilesTable.BindData)dqpd2).v();
        }
        return null;
    }

    @Override
    public final boolean z() {
        return this.b.X();
    }
}
