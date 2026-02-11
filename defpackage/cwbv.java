package defpackage;

import android.content.Context;
import com.google.android.apps.messaging.R;

/* compiled from: PG */
/* loaded from: classes3.dex */
final class cwbv extends fcyz implements fdaw {
    /* synthetic */ Object a;
    /* synthetic */ Object b;
    /* synthetic */ Object c;
    /* synthetic */ Object d;
    final /* synthetic */ cwbw e;
    final /* synthetic */ cwbs f;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cwbv(cwbw cwbwVar, cwbs cwbsVar, fcxy fcxyVar) {
        super(5, fcxyVar);
        this.e = cwbwVar;
        this.f = cwbsVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdaw
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        cwbv cwbvVar = new cwbv(this.e, this.f, (fcxy) obj5);
        cwbvVar.a = (dihq) obj;
        cwbvVar.b = (dihq) obj2;
        cwbvVar.c = (dihq) obj3;
        cwbvVar.d = (dihq) obj4;
        return cwbvVar.b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final Object b(Object obj) throws Throwable {
        fctl.b(obj);
        Object obj2 = this.a;
        Object obj3 = this.b;
        Object obj4 = this.c;
        Object obj5 = this.d;
        fcww fcwwVar = new fcww((byte[]) null);
        fcwwVar.add(obj3);
        if (obj2 != null) {
            fcwwVar.add(obj2);
        }
        if (obj4 != null) {
            fcwwVar.add(obj4);
        }
        if (obj5 != null) {
            fcwwVar.add(obj5);
        }
        ekgb ekgbVarA = ekfv.a(fcva.a(fcwwVar));
        final cwbw cwbwVar = this.e;
        final cwbs cwbsVar = this.f;
        return new cwbx(ekgbVarA, new fdap() { // from class: cwbu
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            /* JADX WARN: Removed duplicated region for block: B:24:0x006e A[PHI: r5
              0x006e: PHI (r5v4 int) = (r5v3 int), (r5v3 int), (r5v7 int), (r5v7 int) binds: [B:23:0x006c, B:26:0x0078, B:11:0x003b, B:14:0x0046] A[DONT_GENERATE, DONT_INLINE]] */
            @Override // defpackage.fdap
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final Object invoke(Object obj6) {
                int i;
                int i2 = cwbsVar.a;
                cwbw cwbwVar2 = cwbwVar;
                String str = (String) obj6;
                int i3 = 1;
                if (i2 == 3) {
                    Context context = cwbwVar2.a;
                    if (fdbq.f(str, context.getString(R.string.call_action))) {
                        i3 = 5;
                    } else if (fdbq.f(str, context.getString(R.string.send_message))) {
                        i3 = 6;
                    } else {
                        i = 7;
                        if (fdbq.f(str, context.getString(R.string.action_people_and_options_group)) || fdbq.f(str, context.getString(R.string.action_people_and_options))) {
                            i3 = i;
                        }
                    }
                } else {
                    Context context2 = cwbwVar2.a;
                    if (fdbq.f(str, context2.getString(R.string.call_action))) {
                        i3 = 2;
                    } else if (fdbq.f(str, context2.getString(R.string.send_message))) {
                        i3 = 3;
                    } else {
                        i = 4;
                        if (fdbq.f(str, context2.getString(R.string.action_people_and_options_group)) || fdbq.f(str, context2.getString(R.string.action_people_and_options))) {
                        }
                    }
                }
                ((ains) cwbwVar2.b.b()).e("Bugle.MiniConversationDetailsPage.Action.Count", i3 - 1);
                return fctx.a;
            }
        });
    }
}
