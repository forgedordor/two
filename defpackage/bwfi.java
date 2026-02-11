package defpackage;

import com.google.common.util.concurrent.ListenableFuture;
import com.google.communication.synapse.security.scytale.NativeMessageEncryptorV2;
import com.google.communication.synapse.security.scytale.PrekeyBundle;
import com.google.communication.synapse.security.scytale.Scope;
import com.google.communication.synapse.security.scytale.UserDevices;
import com.google.media.webrtc.common.StatusOr;
import io.grpc.Status;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class bwfi extends fcyz implements fdat {
    int a;
    final /* synthetic */ bwfq b;
    final /* synthetic */ ekot c;
    Object d;
    private /* synthetic */ Object e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bwfi(fcxy fcxyVar, bwfq bwfqVar, ekot ekotVar) {
        super(2, fcxyVar);
        this.b = bwfqVar;
        this.c = ekotVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((bwfi) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:31:0x014a  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0165  */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        bwkz bwkzVarA;
        Object objC;
        Scope scope;
        NativeMessageEncryptorV2 nativeMessageEncryptorV2;
        Object objC2;
        NativeMessageEncryptorV2 nativeMessageEncryptorV22;
        Scope scope2;
        StatusOr statusOrFromValue;
        ArrayList<PrekeyBundle> arrayList;
        fcyl fcylVar = fcyl.a;
        int i = this.a;
        if (i == 0) {
            fctl.b(obj);
            bwfq bwfqVar = this.b;
            String str = bwfqVar.l.d;
            str.getClass();
            bwfqVar.b.b();
            Scope scopeCreate = Scope.create(((bwkr) bwfqVar.f.b()).b());
            bwkzVarA = ((bwla) bwfqVar.g.b()).a(str);
            eiju eijuVarB = ((bwbn) bwfqVar.h.b()).b(str);
            eijuVarB.getClass();
            this.e = scopeCreate;
            this.d = bwkzVarA;
            this.a = 1;
            objC = fdxs.c(eijuVarB, this);
            if (objC != fcylVar) {
                scope = scopeCreate;
            }
            return fcylVar;
        }
        if (i != 1) {
            nativeMessageEncryptorV22 = (NativeMessageEncryptorV2) this.d;
            scope2 = (Scope) this.e;
            fctl.b(obj);
            objC2 = obj;
            Scope scope3 = scope2;
            nativeMessageEncryptorV2 = nativeMessageEncryptorV22;
            statusOrFromValue = (StatusOr) objC2;
            scope = scope3;
            arrayList = (ArrayList) bwlb.a(statusOrFromValue);
            if (arrayList.isEmpty()) {
                ekrw ekrwVarH = bwfq.a.h();
                ekrwVarH.X(eksq.a, "BugleE2eeEtouffee");
                ((ekrd) ekrwVarH.h("com/google/android/apps/messaging/shared/datamodel/etouffee/impl/EtouffeeSessionSetupImpl$createSessionV2$$inlined$withLegacyPropagatingContext$1", "invokeSuspend", 266, "EtouffeeSessionSetupImpl.kt")).q("Session not created, empty preKeys.");
                return fctx.a;
            }
            Status statusCreateSession = nativeMessageEncryptorV2.createSession(scope, arrayList);
            if (statusCreateSession.f()) {
                return fctx.a;
            }
            throw new fbtf(statusCreateSession);
        }
        bwkz bwkzVar = (bwkz) this.d;
        scope = (Scope) this.e;
        fctl.b(obj);
        bwkzVarA = bwkzVar;
        objC = obj;
        ekot ekotVar = this.c;
        nativeMessageEncryptorV2 = (NativeMessageEncryptorV2) objC;
        Object objA = bwlb.a(nativeMessageEncryptorV2.checkMissingSessions(scope, ekjz.a(ekotVar.v())));
        objA.getClass();
        ekotVar.getClass();
        Set setAv = fcva.av((List) objA);
        ArrayList arrayList2 = new ArrayList();
        Map mapW = ekotVar.w();
        mapW.getClass();
        for (Map.Entry entry : mapW.entrySet()) {
            aubq aubqVar = (aubq) entry.getKey();
            Collection<String> collection = (Collection) entry.getValue();
            ArrayList arrayList3 = new ArrayList();
            for (String str2 : collection) {
                if (setAv.contains(str2)) {
                    arrayList3.add(str2);
                }
            }
            if (!arrayList3.isEmpty()) {
                arrayList2.add(new UserDevices(aubqVar.d, arrayList3));
            }
        }
        if (!arrayList2.isEmpty()) {
            ListenableFuture listenableFutureC = bwkzVarA.c(arrayList2);
            this.e = scope;
            this.d = nativeMessageEncryptorV2;
            this.a = 2;
            objC2 = fdxs.c(listenableFutureC, this);
            if (objC2 != fcylVar) {
                nativeMessageEncryptorV22 = nativeMessageEncryptorV2;
                scope2 = scope;
                Scope scope32 = scope2;
                nativeMessageEncryptorV2 = nativeMessageEncryptorV22;
                statusOrFromValue = (StatusOr) objC2;
                scope = scope32;
                arrayList = (ArrayList) bwlb.a(statusOrFromValue);
                if (arrayList.isEmpty()) {
                }
            }
            return fcylVar;
        }
        ekrw ekrwVarH2 = bwfq.a.h();
        ekrwVarH2.X(eksq.a, "BugleE2eeEtouffee");
        ((ekrd) ekrwVarH2.h("com/google/android/apps/messaging/shared/datamodel/etouffee/impl/EtouffeeSessionSetupImpl$createSessionV2$$inlined$withLegacyPropagatingContext$1", "invokeSuspend", 252, "EtouffeeSessionSetupImpl.kt")).q("No missing devices. No need to fetch prekeys.");
        statusOrFromValue = StatusOr.fromValue(new ArrayList());
        arrayList = (ArrayList) bwlb.a(statusOrFromValue);
        if (arrayList.isEmpty()) {
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        bwfi bwfiVar = new bwfi(fcxyVar, this.b, this.c);
        bwfiVar.e = obj;
        return bwfiVar;
    }
}
