package defpackage;

import java.util.concurrent.CancellationException;

/* compiled from: PG */
/* loaded from: classes8.dex */
public final class cobh extends fcyz implements fdat {
    int a;
    final /* synthetic */ cobl b;
    final /* synthetic */ cnxb c;
    private /* synthetic */ Object d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cobh(fcxy fcxyVar, cobl coblVar, cnxb cnxbVar) {
        super(2, fcxyVar);
        this.b = coblVar;
        this.c = cnxbVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((cobh) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:26:0x0012 */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x004d, code lost:
    
        if (r12.b(r1, r11) == r0) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0082, code lost:
    
        if (defpackage.fdin.a(r1, r4, r11) != r0) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0084, code lost:
    
        return r0;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [fcyl] */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r0v9, types: [ekrz] */
    /* JADX WARN: Type inference failed for: r12v16, types: [ekrw] */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        Object obj2;
        ?? r0 = fcyl.a;
        int i = this.a;
        try {
            try {
            } catch (CancellationException e) {
                fcyh fcyhVarA = eicg.a(fdmk.a);
                cobi cobiVar = new cobi(null, this.b, e);
                this.a = 2;
                obj2 = r0;
            }
            if (i == 0) {
                fctl.b(obj);
                ekrw ekrwVarH = cobl.a.h();
                ekrwVarH.X(eksq.a, "BugleTelephony");
                ((ekrd) ekrwVarH.h("com/google/android/apps/messaging/shared/telephony/forwardsync/workorganizer/PausingForwardSyncWorkOrganizer$processBatches$lambda$3$$inlined$asyncPropagatingLegacy$default$1", "invokeSuspend", 183, "PausingForwardSyncWorkOrganizer.kt")).q("Starting processBatches");
                coaw coawVar = this.b.b;
                cnxb cnxbVar = this.c;
                this.a = 1;
                obj2 = r0;
            } else {
                if (i != 1) {
                    fctl.b(obj);
                    throw new fcta();
                }
                fctl.b(obj);
            }
            ?? H = cobl.a.h();
            r0 = eksq.a;
            H.X(r0, "BugleTelephony");
            ((ekrd) H.h("com/google/android/apps/messaging/shared/telephony/forwardsync/workorganizer/PausingForwardSyncWorkOrganizer$processBatches$lambda$3$$inlined$asyncPropagatingLegacy$default$1", "invokeSuspend", 198, "PausingForwardSyncWorkOrganizer.kt")).q("processBatches Ended");
            this.b.g.set(null);
            return fctx.a;
        } catch (Throwable th) {
            ekrw ekrwVarH2 = cobl.a.h();
            ekrwVarH2.X(eksq.a, "BugleTelephony");
            ((ekrd) ekrwVarH2.h("com/google/android/apps/messaging/shared/telephony/forwardsync/workorganizer/PausingForwardSyncWorkOrganizer$processBatches$lambda$3$$inlined$asyncPropagatingLegacy$default$1", "invokeSuspend", 198, "PausingForwardSyncWorkOrganizer.kt")).q("processBatches Ended");
            this.b.g.set(null);
            throw th;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        cobh cobhVar = new cobh(fcxyVar, this.b, this.c);
        cobhVar.d = obj;
        return cobhVar;
    }
}
