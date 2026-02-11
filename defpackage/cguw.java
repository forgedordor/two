package defpackage;

/* compiled from: PG */
/* loaded from: classes8.dex */
final class cguw extends fcyz implements fdau {
    int a;
    /* synthetic */ Object b;
    final /* synthetic */ aqny c;
    final /* synthetic */ aujb d;
    private /* synthetic */ Object e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cguw(aqny aqnyVar, aujb aujbVar, fcxy fcxyVar) {
        super(3, fcxyVar);
        this.c = aqnyVar;
        this.d = aujbVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdau
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2, Object obj3) {
        cguw cguwVar = new cguw(this.c, this.d, (fcxy) obj3);
        cguwVar.e = (cgva) obj;
        cguwVar.b = (cayy) obj2;
        return cguwVar.b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x016d, code lost:
    
        if (r13 == r0) goto L50;
     */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        cayy cayyVar;
        aujb aujbVar;
        Exception exc;
        fcyl fcylVar = fcyl.a;
        int i = this.a;
        if (i == 0) {
            fctl.b(obj);
            cgva cgvaVar = (cgva) this.e;
            cayyVar = (cayy) this.b;
            if (this.c.a()) {
                aujb aujbVar2 = this.d;
                cide cideVar = (cide) cidf.a.createBuilder();
                cideVar.getClass();
                cidi cidiVar = cgvaVar.f;
                if (cidiVar == null) {
                    cidiVar = cidi.a;
                }
                cidiVar.getClass();
                cidh cidhVar = (cidh) cidiVar.toBuilder();
                cidhVar.getClass();
                cidg.b(cidj.a(cidhVar), cideVar);
                cidf cidfVarA = cidg.a(cideVar);
                aubq aubqVar = cgvaVar.c;
                if (aubqVar == null) {
                    aubqVar = aubq.a;
                }
                aubq aubqVar2 = aubqVar;
                aubqVar2.getClass();
                awky awkyVar = cgvaVar.g;
                if (awkyVar == null) {
                    awkyVar = awky.a;
                }
                awkyVar.getClass();
                awjl awjlVarA = awjj.a(awkyVar);
                boolean z = cgvaVar.e;
                aufs aufsVar = (aufs) aufx.a.createBuilder();
                aufsVar.getClass();
                aufy.c(aufw.CONTROL, aufsVar);
                aufy.b(aufu.HIGH, aufsVar);
                aufy.d(aufsVar);
                efnn efnnVar = aujbVar2.e;
                Class<?> cls = cidfVarA.getClass();
                aufx aufxVarA = aufy.a(aufsVar);
                int i2 = fdcj.a;
                try {
                    chfd chfdVar = new chfd(cidfVarA, new fdbi(cidf.class), efnnVar.b(new fdbi(cls)).b);
                    this.e = cayyVar;
                    this.b = aujbVar2;
                    this.a = 1;
                    try {
                        obj = aujbVar2.e(chfdVar, aubqVar2, awjlVarA, aufxVarA, z, this);
                        if (obj != fcylVar) {
                            aujbVar = aujbVar2;
                            return aujbVar.b((chvf) obj, cayyVar);
                        }
                    } catch (Exception e) {
                        e = e;
                    }
                } catch (Exception e2) {
                    e = e2;
                }
            } else {
                aujb aujbVar3 = this.d;
                cide cideVar2 = (cide) cidf.a.createBuilder();
                cideVar2.getClass();
                cidi cidiVar2 = cgvaVar.f;
                if (cidiVar2 == null) {
                    cidiVar2 = cidi.a;
                }
                cidiVar2.getClass();
                cidh cidhVar2 = (cidh) cidiVar2.toBuilder();
                cidhVar2.getClass();
                cidg.b(cidj.a(cidhVar2), cideVar2);
                cidf cidfVarA2 = cidg.a(cideVar2);
                aubq aubqVar3 = cgvaVar.d;
                if (aubqVar3 == null) {
                    aubqVar3 = aubq.a;
                }
                aubq aubqVar4 = aubqVar3;
                aubqVar4.getClass();
                aubq aubqVar5 = cgvaVar.c;
                if (aubqVar5 == null) {
                    aubqVar5 = aubq.a;
                }
                aubq aubqVar6 = aubqVar5;
                aubqVar6.getClass();
                boolean z2 = cgvaVar.e;
                aufs aufsVar2 = (aufs) aufx.a.createBuilder();
                aufsVar2.getClass();
                aufy.c(aufw.CONTROL, aufsVar2);
                aufy.b(aufu.HIGH, aufsVar2);
                aufy.d(aufsVar2);
                fcyh fcyhVar = aujbVar3.b;
                aufx aufxVarA2 = aufy.a(aufsVar2);
                fcyh fcyhVarA = eicg.a(fcyhVar);
                cguv cguvVar = new cguv(null, aujbVar3, aubqVar4, cidfVarA2, aubqVar6, aufxVarA2, z2, cayyVar);
                this.e = null;
                this.a = 2;
                obj = fdin.a(fcyhVarA, cguvVar, this);
            }
            return fcylVar;
        }
        if (i != 1) {
            fctl.b(obj);
            return (cbcw) obj;
        }
        aujbVar = (aujb) this.b;
        cayy cayyVar2 = (cayy) this.e;
        try {
            fctl.b(obj);
            cayyVar = cayyVar2;
            try {
                return aujbVar.b((chvf) obj, cayyVar);
            } catch (Exception e3) {
                e = e3;
            }
        } catch (Exception e4) {
            exc = e4;
        }
        exc = e;
        ((ekrd) ((ekrd) aujb.a.j()).g(exc).h("com/google/android/apps/messaging/shared/chatapi/protomessage/workhandler/RcsProtoMessageSenderHandler", "handleWorkForDestination", 92, "RcsProtoMessageSenderHandler.kt")).q("RCS proto message send failed.");
        return cbcw.k();
    }
}
