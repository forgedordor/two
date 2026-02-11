package defpackage;

import j$.util.Optional;
import j$.util.function.Function$CC;
import java.util.ArrayList;
import java.util.function.Function;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class awzm {
    private static final ekrg c = ekrg.c("com/google/android/apps/messaging/shared/core/myidentity/MyIdentityPhoneDetails");
    public final Optional a;
    public final awvj b;
    private final awyv d;
    private final alrj e;
    private final fdjx f;
    private final arpj g;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public awzm(awyv awyvVar, Optional optional, alrj alrjVar, awvj awvjVar, fdjx fdjxVar, arpj arpjVar) {
        alrjVar.getClass();
        awvjVar.getClass();
        fdjxVar.getClass();
        this.d = awyvVar;
        this.a = optional;
        this.e = alrjVar;
        this.b = awvjVar;
        this.f = fdjxVar;
        this.g = arpjVar;
        if (awyvVar.a.a() != awxl.a) {
            throw new IllegalArgumentException("Failed requirement.");
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final alqm a() {
        return this.e.c((String) this.d.c().get(), new ejxr() { // from class: awzh
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.ejxr
            public final Object get() {
                return Optional.empty();
            }
        });
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00e9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final alqm b() {
        Object next;
        awzm awzmVar;
        arpj arpjVar = this.g;
        if (arpjVar.a() && this.d.f()) {
            return a();
        }
        this.a.isPresent();
        awyv awyvVar = this.d;
        ekhx ekhxVarA = awyvVar.a();
        ekhxVarA.getClass();
        ArrayList arrayList = new ArrayList();
        for (Object obj : ekhxVarA) {
            Integer num = (Integer) obj;
            if (num == null || num.intValue() != -1) {
                arrayList.add(obj);
            }
        }
        fdft fdftVar = new fdft((fdfu) fdey.j(fcva.ax(arrayList), new fdap() { // from class: awzi
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            /* JADX WARN: Type inference failed for: r0v2, types: [dghj, java.lang.Object] */
            @Override // defpackage.fdap
            public final Object invoke(Object obj2) {
                Integer num2 = (Integer) obj2;
                ?? r0 = this.a.a.get();
                num2.getClass();
                return r0.g(num2.intValue());
            }
        }));
        while (true) {
            if (!fdftVar.hasNext()) {
                next = null;
                break;
            }
            next = fdftVar.next();
            if (((Optional) next).isPresent()) {
                break;
            }
        }
        Optional optional = (Optional) next;
        dggk dggkVar = optional != null ? (dggk) optional.get() : null;
        if (dggkVar == null) {
            Optional optionalC = awyvVar.c();
            final fdap fdapVar = new fdap() { // from class: awzj
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdap
                public final Object invoke(Object obj2) {
                    return this.a.a();
                }
            };
            Optional map = optionalC.map(new Function() { // from class: awzk
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.util.function.Function
                /* renamed from: andThen */
                public final /* synthetic */ Function mo536andThen(Function function) {
                    return Function$CC.$default$andThen(this, function);
                }

                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.util.function.Function
                public final Object apply(Object obj2) {
                    return fdapVar.invoke(obj2);
                }

                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                public final /* synthetic */ Function compose(Function function) {
                    return Function$CC.$default$compose(this, function);
                }
            });
            map.getClass();
            return (alqm) fdct.b(map);
        }
        if (arpjVar.a()) {
            ekrg ekrgVar = c;
            ekrw ekrwVarJ = ekrgVar.j();
            ekrz ekrzVar = eksq.a;
            ekrwVarJ.X(ekrzVar, "BugleCME");
            ((ekrd) ekrwVarJ.h("com/google/android/apps/messaging/shared/core/myidentity/MyIdentityPhoneDetails", "getPhoneMessagingIdentity", 77, "MyIdentityPhoneDetails.kt")).q("MyIdentity is not marked verified but is RCS provisioned");
            ekhx ekhxVarB = awyvVar.b();
            ekhxVarB.getClass();
            axcw axcwVar = (axcw) fcva.O(ekhxVarB);
            Optional optionalE = awyvVar.e();
            optionalE.getClass();
            String str = (String) fdct.b(optionalE);
            if (axcwVar == null || str == null) {
                awzmVar = this;
            } else {
                ekrw ekrwVarH = ekrgVar.h();
                ekrwVarH.X(ekrzVar, "BugleCME");
                ((ekrd) ekrwVarH.h("com/google/android/apps/messaging/shared/core/myidentity/MyIdentityPhoneDetails", "getPhoneMessagingIdentity", 81, "MyIdentityPhoneDetails.kt")).q("Marking MyIdentity verified from provisioning");
                awzmVar = this;
                auvw.k(this.f, null, null, new awzl(awzmVar, dggkVar, axcwVar, str, null), 3);
            }
        }
        return awzmVar.e.d(dggkVar);
    }
}
