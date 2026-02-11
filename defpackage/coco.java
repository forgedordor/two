package defpackage;

import j$.util.DesugarCollections;
import java.util.Collection;
import java.util.List;
import java.util.NoSuchElementException;

/* compiled from: PG */
/* loaded from: classes8.dex */
public final class coco {
    public static final cczi a = cdag.f(cdag.b, "forward_sync_max_merged_spot_syncs", 20);
    public static final fctc b = fctd.a(new fdae() { // from class: cocn
        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        @Override // defpackage.fdae
        public final Object invoke() {
            cczi ccziVar = coco.a;
            return new cocp(new fdat() { // from class: cocl
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                /* JADX WARN: Removed duplicated region for block: B:23:0x0059  */
                @Override // defpackage.fdat
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public final Object a(Object obj, Object obj2) {
                    cnyz cnyzVar = (cnyz) obj;
                    Collection collection = (Collection) obj2;
                    cczi ccziVar2 = coco.a;
                    cnyzVar.getClass();
                    collection.getClass();
                    boolean z = false;
                    if (cobt.g(cnyzVar) && cobt.d(collection)) {
                        if (cobt.c(collection)) {
                            Object obj3 = null;
                            boolean z2 = false;
                            for (Object obj4 : collection) {
                                if (cobt.f((cnyz) obj4)) {
                                    if (z2) {
                                        throw new IllegalArgumentException("Collection contains more than one matching element.");
                                    }
                                    z2 = true;
                                    obj3 = obj4;
                                }
                            }
                            if (!z2) {
                                throw new NoSuchElementException("Collection contains no element matching the predicate.");
                            }
                            if (!cocb.c((cnyz) obj3, cnyzVar)) {
                                z = true;
                            }
                        }
                    }
                    return Boolean.valueOf(z);
                }
            }, new fdat() { // from class: cocm
                /* JADX DEBUG: Class process forced to load method for inline: cnzh.a(cnys):cnyt */
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdat
                public final Object a(Object obj, Object obj2) {
                    cnyz cnyzVar = (cnyz) obj;
                    Collection collection = (Collection) obj2;
                    cczi ccziVar2 = coco.a;
                    cnyzVar.getClass();
                    collection.getClass();
                    boolean z = false;
                    Object obj3 = null;
                    for (Object obj4 : collection) {
                        if (cobt.g((cnyz) obj4)) {
                            if (z) {
                                throw new IllegalArgumentException("Collection contains more than one matching element.");
                            }
                            z = true;
                            obj3 = obj4;
                        }
                    }
                    if (!z) {
                        throw new NoSuchElementException("Collection contains no element matching the predicate.");
                    }
                    cnyz cnyzVar2 = (cnyz) obj3;
                    cnyu cnyuVar = (cnyu) cnyzVar2.toBuilder();
                    cnyuVar.getClass();
                    DesugarCollections.unmodifiableList(((cnyz) cnyuVar.instance).h).getClass();
                    cnyuVar.copyOnWrite();
                    cnyz cnyzVar3 = (cnyz) cnyuVar.instance;
                    cnyzVar3.a();
                    cnyzVar3.h.add(cnyzVar);
                    cnys cnysVar = (cnys) cnzi.b(cnyuVar).toBuilder();
                    cnysVar.getClass();
                    evvp evvpVar = ((cnyt) cnysVar.instance).e;
                    if (evvpVar == null) {
                        evvpVar = evvp.a;
                    }
                    evvpVar.getClass();
                    evvp evvpVar2 = (cnyzVar.c == 5 ? (cnyt) cnyzVar.d : cnyt.a).d;
                    if (evvpVar2 == null) {
                        evvpVar2 = evvp.a;
                    }
                    evvpVar2.getClass();
                    cnzh.c(cobu.a(evvpVar, evvpVar2), cnysVar);
                    evvp evvpVar3 = ((cnyt) cnysVar.instance).f;
                    if (evvpVar3 == null) {
                        evvpVar3 = evvp.a;
                    }
                    evvpVar3.getClass();
                    evvp evvpVar4 = (cnyzVar.c == 5 ? (cnyt) cnyzVar.d : cnyt.a).d;
                    if (evvpVar4 == null) {
                        evvpVar4 = evvp.a;
                    }
                    evvpVar4.getClass();
                    evvp evvpVar5 = evxc.a;
                    evxb evxbVar = evxb.a;
                    evxbVar.getClass();
                    if (evxbVar.compare(evvpVar3, evvpVar4) < 0) {
                        evvpVar3 = evvpVar4;
                    }
                    cnzh.d(evvpVar3, cnysVar);
                    cnzi.f(cnzh.a(cnysVar), cnyuVar);
                    cnyz cnyzVarC = cnzi.c(cnyuVar);
                    List listAi = fcva.ai(fcva.ag(collection, cnyzVar2), cnyzVarC);
                    evqs evqsVar = cnyzVarC.e;
                    evqsVar.getClass();
                    return new cobx(listAi, 7, fcva.b(new cobv(cnyzVar, evqsVar)), ((long) cnyzVarC.h.size()) >= ((Number) coco.a.e()).longValue() ? enqq.TOO_MANY_SPOT_SYNCS : null);
                }
            });
        }
    });
}
