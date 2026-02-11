package defpackage;

import j$.time.Instant;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.List;

/* compiled from: PG */
/* loaded from: classes6.dex */
final class avir extends fcyz implements fdap {
    Object a;
    int b;
    final /* synthetic */ List c;
    final /* synthetic */ avit d;
    final /* synthetic */ Instant e;
    final /* synthetic */ List f;
    final /* synthetic */ List g;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public avir(List list, avit avitVar, Instant instant, List list2, List list3, fcxy fcxyVar) {
        super(1, fcxyVar);
        this.c = list;
        this.d = avitVar;
        this.e = instant;
        this.f = list2;
        this.g = list3;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r1v10, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r1v11, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r1v9, resolved type: java.lang.Object */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x00b8, code lost:
    
        if (r13 != r0) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x00d1, code lost:
    
        if (r13 != r0) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x00eb, code lost:
    
        if (r13 != r0) goto L34;
     */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        List list;
        List list2;
        List list3;
        fcyl fcylVar = fcyl.a;
        int i = this.b;
        if (i == 0) {
            fctl.b(obj);
            List list4 = this.c;
            avit avitVar = this.d;
            Instant instant = this.e;
            instant.getClass();
            this.a = list4;
            this.b = 1;
            obj = avitVar.c.e(instant, this);
            list = list4;
            if (obj != fcylVar) {
            }
            return fcylVar;
        }
        if (i == 1) {
            Object obj2 = this.a;
            fctl.b(obj);
            list = obj2;
        } else if (i == 2) {
            Object obj3 = this.a;
            fctl.b(obj);
            list2 = obj3;
            list2.addAll((Collection) obj);
            avit avitVar2 = this.d;
            Instant instant2 = this.e;
            instant2.getClass();
            this.a = null;
            this.b = 4;
            obj = avitVar2.c.l(instant2, this);
        } else {
            if (i != 3) {
                fctl.b(obj);
                final List list5 = (List) obj;
                return Boolean.valueOf(((Boolean) this.d.e.b()).booleanValue() ? fcva.x(this.f, new fdap() { // from class: aviq
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.fdap
                    public final Object invoke(Object obj4) {
                        return Boolean.valueOf(list5.contains(Long.valueOf(((avcy) obj4).a)));
                    }
                }) : this.g.removeAll(list5));
            }
            Object obj4 = this.a;
            fctl.b(obj);
            list3 = obj4;
            list3.addAll((Collection) obj);
            avit avitVar22 = this.d;
            Instant instant22 = this.e;
            instant22.getClass();
            this.a = null;
            this.b = 4;
            obj = avitVar22.c.l(instant22, this);
        }
        avit avitVar3 = this.d;
        HashSet hashSet = new HashSet();
        ArrayList arrayList = new ArrayList();
        for (Object obj5 : (Iterable) obj) {
            avdp avdpVar = (avdp) obj5;
            if (hashSet.add(((Boolean) avitVar3.e.b()).booleanValue() ? fcwm.d(avdpVar.j, avdpVar.l, avdpVar.d, avdpVar.c) : fcwm.d(avdpVar.j, avdpVar.d, avdpVar.c))) {
                arrayList.add(obj5);
            }
        }
        list.addAll(arrayList);
        if (((Boolean) avitVar3.e.b()).booleanValue()) {
            List list6 = this.f;
            avdr avdrVar = avitVar3.c;
            Instant instant3 = this.e;
            instant3.getClass();
            this.a = list6;
            this.b = 2;
            obj = avdrVar.g(instant3, this);
            list2 = list6;
        } else {
            List list7 = this.g;
            avdr avdrVar2 = avitVar3.c;
            Instant instant4 = this.e;
            instant4.getClass();
            this.a = list7;
            this.b = 3;
            obj = avdrVar2.f(instant4, this);
            list3 = list7;
        }
        return fcylVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdap
    public final /* bridge */ /* synthetic */ Object invoke(Object obj) {
        return new avir(this.c, this.d, this.e, this.f, this.g, (fcxy) obj).b(fctx.a);
    }
}
