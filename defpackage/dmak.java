package defpackage;

/* compiled from: PG */
/* loaded from: classes4.dex */
final class dmak extends fcyz implements fdat {
    int a;
    final /* synthetic */ dmao b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dmak(dmao dmaoVar, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.b = dmaoVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((dmak) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x00a0, code lost:
    
        if (r1.f.fO(r2, r10) != r0) goto L29;
     */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0049 A[Catch: all -> 0x0021, TryCatch #0 {all -> 0x0021, blocks: (B:7:0x0019, B:13:0x0026, B:15:0x002c, B:17:0x0030, B:20:0x0043, B:22:0x0049, B:23:0x0066, B:8:0x001d), top: B:31:0x000e }] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0066 A[Catch: all -> 0x0021, TRY_LEAVE, TryCatch #0 {all -> 0x0021, blocks: (B:7:0x0019, B:13:0x0026, B:15:0x002c, B:17:0x0030, B:20:0x0043, B:22:0x0049, B:23:0x0066, B:8:0x001d), top: B:31:0x000e }] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:24:0x006c -> B:13:0x0026). Please report as a decompilation issue!!! */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        fcyl fcylVar = fcyl.a;
        int i = this.a;
        try {
        } catch (Throwable th) {
            ekrw ekrwVarJ = dmao.a.j();
            ekrwVarJ.X(eksq.a, "HugoAudio");
            ((ekrd) ((ekrd) ekrwVarJ).g(th).h("com/google/android/libraries/compose/audio/source/FileAudioSource$launchInputCoroutine$1", "invokeSuspend", 100, "FileAudioSource.kt")).q("Error in decoding input coroutine.");
            dmao dmaoVar = this.b;
            dmaoVar.c = false;
            dlyn dlynVar = new dlyn(th);
            this.a = 3;
        }
        if (i == 0) {
            fctl.b(obj);
        } else {
            if (i == 1) {
                fctl.b(obj);
                if (((dlwx) obj) == dlwx.c) {
                    this.a = 2;
                    if (fdnh.a(this) != fcylVar) {
                    }
                    return fcylVar;
                }
                ekrw ekrwVarE = dmao.a.e();
                ekrwVarE.X(eksq.a, "HugoAudio");
                ((ekrd) ekrwVarE.h("com/google/android/libraries/compose/audio/source/FileAudioSource$launchInputCoroutine$1", "invokeSuspend", 93, "FileAudioSource.kt")).q("Reached end of input file, stopping input coroutine.");
                this.b.d = true;
                return fctx.a;
            }
            if (i != 2) {
                fctl.b(obj);
                return fctx.a;
            }
            fctl.b(obj);
        }
        dmao dmaoVar2 = this.b;
        if (dmaoVar2.c && !dmaoVar2.d) {
            dlwu dlwuVar = dmaoVar2.b;
            this.a = 1;
            obj = fdin.a(dlwuVar.b, new dlws(dlwuVar, null), this);
            if (obj != fcylVar) {
                if (((dlwx) obj) == dlwx.c) {
                }
            }
            return fcylVar;
        }
        return fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new dmak(this.b, fcxyVar);
    }
}
