package defpackage;

import com.google.android.apps.messaging.shared.api.messaging.selfidentity.SelfIdentityId;
import j$.util.Optional;

/* compiled from: PG */
/* loaded from: classes6.dex */
final class aoed extends fcyz implements fdat {
    Object a;
    Object b;
    Object c;
    Object d;
    Object e;
    Object f;
    int g;
    final /* synthetic */ SelfIdentityId h;
    final /* synthetic */ aoeg i;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public aoed(SelfIdentityId selfIdentityId, aoeg aoegVar, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.h = selfIdentityId;
        this.i = aoegVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((aoed) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r1v20, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00db  */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        SelfIdentityId selfIdentityId;
        Object obj2;
        btzd btzdVar;
        awxn awxnVar;
        SelfIdentityId selfIdentityId2;
        final aofr aofrVarA;
        Object objF;
        Object obj3;
        aods aodsVar;
        Object obj4;
        fcsu fcsuVar;
        Object obj5;
        fcyl fcylVar = fcyl.a;
        int i = this.g;
        if (i == 0) {
            fctl.b(obj);
            SelfIdentityId selfIdentityIdA = this.h;
            if (selfIdentityIdA.d()) {
                selfIdentityIdA = aofa.a(selfIdentityIdA.c(), this.i.a.a(selfIdentityIdA.c()));
            }
            eiju eijuVarC = this.i.a.c(selfIdentityIdA.a());
            this.a = selfIdentityIdA;
            this.g = 1;
            Object objC = fdxs.c(eijuVarC, this);
            if (objC != fcylVar) {
                selfIdentityId = selfIdentityIdA;
                obj = objC;
            }
            return fcylVar;
        }
        if (i != 1) {
            if (i != 2) {
                Object obj6 = this.f;
                Object obj7 = this.e;
                obj3 = this.d;
                obj2 = this.c;
                aods aodsVar2 = (aods) this.b;
                obj5 = (awxn) this.a;
                fctl.b(obj);
                fcsuVar = obj7;
                aodsVar = aodsVar2;
                obj4 = obj6;
                return Optional.of(aodsVar.a((awxn) obj2, (Optional) obj3, fcsuVar, (Optional) obj4, aodx.a(fcva.F((Iterable) obj, obj5))));
            }
            awxnVar = (awxn) this.b;
            selfIdentityId2 = (SelfIdentityId) this.a;
            fctl.b(obj);
            btzdVar = (btzd) obj;
            obj2 = awxnVar;
            selfIdentityId = selfIdentityId2;
            aofrVarA = aofs.a(Optional.ofNullable(btzdVar));
            if (aofrVarA == null) {
                aofrVarA = this.i.g.a();
            }
            aoeg aoegVar = this.i;
            obj2.getClass();
            Optional optionalOf = Optional.of(selfIdentityId);
            fcsu fcsuVar2 = new fcsu() { // from class: aoec
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fcsu
                public final Object b() {
                    return aofrVarA;
                }
            };
            Object objOfNullable = Optional.ofNullable(btzdVar);
            this.a = obj2;
            aods aodsVar3 = aoegVar.b;
            this.b = aodsVar3;
            this.c = obj2;
            this.d = optionalOf;
            this.e = fcsuVar2;
            this.f = objOfNullable;
            this.g = 3;
            objF = aoegVar.a.f(this);
            if (objF != fcylVar) {
                obj3 = optionalOf;
                aodsVar = aodsVar3;
                obj4 = objOfNullable;
                obj = objF;
                fcsuVar = fcsuVar2;
                obj5 = obj2;
                return Optional.of(aodsVar.a((awxn) obj2, (Optional) obj3, fcsuVar, (Optional) obj4, aodx.a(fcva.F((Iterable) obj, obj5))));
            }
            return fcylVar;
        }
        selfIdentityId = (SelfIdentityId) this.a;
        fctl.b(obj);
        awxn awxnVar2 = (awxn) obj;
        aogn aognVar = (aogn) fdct.b(this.i.c);
        if (aognVar == null) {
            obj2 = awxnVar2;
            btzdVar = null;
            aofrVarA = aofs.a(Optional.ofNullable(btzdVar));
            if (aofrVarA == null) {
            }
            aoeg aoegVar2 = this.i;
            obj2.getClass();
            Optional optionalOf2 = Optional.of(selfIdentityId);
            fcsu fcsuVar22 = new fcsu() { // from class: aoec
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fcsu
                public final Object b() {
                    return aofrVarA;
                }
            };
            Object objOfNullable2 = Optional.ofNullable(btzdVar);
            this.a = obj2;
            aods aodsVar32 = aoegVar2.b;
            this.b = aodsVar32;
            this.c = obj2;
            this.d = optionalOf2;
            this.e = fcsuVar22;
            this.f = objOfNullable2;
            this.g = 3;
            objF = aoegVar2.a.f(this);
            if (objF != fcylVar) {
            }
            return fcylVar;
        }
        axcm axcmVarB = awxnVar2.b();
        this.a = selfIdentityId;
        this.b = awxnVar2;
        this.g = 2;
        Object objF2 = aognVar.f(axcmVarB, this);
        if (objF2 != fcylVar) {
            SelfIdentityId selfIdentityId3 = selfIdentityId;
            awxnVar = awxnVar2;
            obj = objF2;
            selfIdentityId2 = selfIdentityId3;
            btzdVar = (btzd) obj;
            obj2 = awxnVar;
            selfIdentityId = selfIdentityId2;
            aofrVarA = aofs.a(Optional.ofNullable(btzdVar));
            if (aofrVarA == null) {
            }
            aoeg aoegVar22 = this.i;
            obj2.getClass();
            Optional optionalOf22 = Optional.of(selfIdentityId);
            fcsu fcsuVar222 = new fcsu() { // from class: aoec
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fcsu
                public final Object b() {
                    return aofrVarA;
                }
            };
            Object objOfNullable22 = Optional.ofNullable(btzdVar);
            this.a = obj2;
            aods aodsVar322 = aoegVar22.b;
            this.b = aodsVar322;
            this.c = obj2;
            this.d = optionalOf22;
            this.e = fcsuVar222;
            this.f = objOfNullable22;
            this.g = 3;
            objF = aoegVar22.a.f(this);
            if (objF != fcylVar) {
            }
        }
        return fcylVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new aoed(this.h, this.i, fcxyVar);
    }
}
