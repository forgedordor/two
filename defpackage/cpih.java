package defpackage;

import com.google.android.apps.messaging.shared.datamodel.databasegen.tabledefinitions.ParticipantsTable;
import j$.util.Optional;
import j$.util.function.Function$CC;
import java.util.ArrayList;
import java.util.function.Function;

/* compiled from: PG */
/* loaded from: classes3.dex */
final class cpih extends fcyz implements fdat {
    int a;
    final /* synthetic */ cpii b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cpih(cpii cpiiVar, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.b = cpiiVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((cpih) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Another duplicated slice has different insns count: {[]}, finally: {[INVOKE, MOVE_EXCEPTION, INVOKE, MOVE_EXCEPTION] complete} */
    /* JADX DEBUG: Another duplicated slice has different insns count: {[]}, finally: {[THROW] complete} */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r5v9, resolved type: E */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x00c3, code lost:
    
        if (r8.c(r7) == r0) goto L50;
     */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        fcyl fcylVar = fcyl.a;
        int i = this.a;
        fctl.b(obj);
        if (i != 0) {
            if (i == 1) {
            }
            return fctx.a;
        }
        cpii cpiiVar = this.b;
        this.a = 1;
        obj = cpiiVar.b(this);
        if (obj != fcylVar) {
        }
        return fcylVar;
        if (((Boolean) obj).booleanValue()) {
            cpii cpiiVar2 = this.b;
            if (!cpiiVar2.b) {
                eieu eieuVarH = eiiy.h("BlockListResolver#initialize");
                try {
                    bsbo bsboVarE = ParticipantsTable.e();
                    bsboVarE.A("BlockListResolver#initialize2");
                    bsboVarE.f(new Function() { // from class: cpib
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // java.util.function.Function
                        /* renamed from: andThen */
                        public final /* synthetic */ Function mo536andThen(Function function) {
                            return Function$CC.$default$andThen(this, function);
                        }

                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // java.util.function.Function
                        public final Object apply(Object obj2) {
                            int i2 = cpii.c;
                            return ((brzh) obj2).f;
                        }

                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        public final /* synthetic */ Function compose(Function function) {
                            return Function$CC.$default$compose(this, function);
                        }
                    });
                    bsboVarE.h(new Function() { // from class: cpic
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // java.util.function.Function
                        /* renamed from: andThen */
                        public final /* synthetic */ Function mo536andThen(Function function) {
                            return Function$CC.$default$andThen(this, function);
                        }

                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // java.util.function.Function
                        public final Object apply(Object obj2) {
                            bsbx bsbxVar = (bsbx) obj2;
                            int i2 = cpii.c;
                            bsbxVar.c();
                            return bsbxVar;
                        }

                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        public final /* synthetic */ Function compose(Function function) {
                            return Function$CC.$default$compose(this, function);
                        }
                    });
                    brzj brzjVar = (brzj) bsboVarE.b().q(ParticipantsTable.c.f);
                    try {
                        ekgb ekgbVarL = brzjVar.l();
                        brzjVar.close();
                        ekgbVarL.getClass();
                        ArrayList<String> arrayList = new ArrayList();
                        ekqh it = ekgbVarL.iterator();
                        while (it.hasNext()) {
                            E next = it.next();
                            String str = (String) next;
                            if (str != null && str.length() != 0) {
                                arrayList.add(next);
                            }
                        }
                        for (String str2 : arrayList) {
                            Optional optionalA = ((cpio) cpiiVar2.a.b()).a(str2);
                            if (optionalA.isPresent() && !((Boolean) optionalA.get()).booleanValue()) {
                                cpiiVar2.e(str2, false);
                            }
                        }
                        cpiiVar2.b = true;
                        fczl.a(eieuVarH, null);
                    } finally {
                    }
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        fczl.a(eieuVarH, th);
                        throw th2;
                    }
                }
            }
            cpii cpiiVar3 = this.b;
            this.a = 2;
        }
        return fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new cpih(this.b, fcxyVar);
    }
}
