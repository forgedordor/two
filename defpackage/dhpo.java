package defpackage;

import java.security.GeneralSecurityException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dhpo implements dhpk {
    private static final ekrg a = ekrg.c("com/google/android/libraries/abuse/hades/moirai/download/DefaultBinaryTransparencyVerifier");
    private final dhro b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dhpo(dhro dhroVar) {
        dhroVar.getClass();
        this.b = dhroVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static final int b(etqy etqyVar, byte[] bArr) throws GeneralSecurityException {
        erqs.a();
        eqsw eqswVar = (eqsw) eqso.f(bArr).h(erfz.a, eqsw.class);
        try {
            etqm etqmVar = etqyVar.c;
            if (etqmVar == null) {
                etqmVar = etqm.a;
            }
            byte[] bArrI = etqmVar.c.I();
            etqm etqmVar2 = etqyVar.c;
            if (etqmVar2 == null) {
                etqmVar2 = etqm.a;
            }
            eqswVar.a(bArrI, etqmVar2.b.I());
            return 0;
        } catch (GeneralSecurityException unused) {
            ((ekrd) a.j().h("com/google/android/libraries/abuse/hades/moirai/download/DefaultBinaryTransparencyVerifier", "verifyProtectionLogRootSignature", 100, "DefaultBinaryTransparencyVerifier.kt")).q("Failure verifying log root signature.");
            return fdbq.f(etqyVar, etqy.a) ? 7 : 3;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x001d  */
    @Override // defpackage.dhpk
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(byte[] bArr, etqy etqyVar, dhvy dhvyVar, fcxy fcxyVar) throws Throwable {
        dhpn dhpnVar;
        dhpj dhpjVar;
        List listR;
        etqy etqyVar2 = etqyVar;
        if (fcxyVar instanceof dhpn) {
            dhpnVar = (dhpn) fcxyVar;
            int i = dhpnVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                dhpnVar.c = i - Integer.MIN_VALUE;
            } else {
                dhpnVar = new dhpn(this, fcxyVar);
            }
        }
        Object objD = dhpnVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = dhpnVar.c;
        if (i2 == 0) {
            fctl.b(objD);
            int iB = b(etqyVar2, bArr);
            if (iB != 0) {
                return new dhpj(iB, 6);
            }
            dhro dhroVar = this.b;
            dhpnVar.d = etqyVar2;
            dhpnVar.c = 1;
            objD = dhroVar.d(dhvyVar, dhpnVar);
            if (objD == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            etqyVar2 = dhpnVar.d;
            fctl.b(objD);
        }
        byte[] bArr2 = (byte[]) objD;
        try {
            etqm etqmVar = etqyVar2.c;
            if (etqmVar == null) {
                etqmVar = etqm.a;
            }
            byte[] bArrI = etqmVar.b.I();
            bArrI.getClass();
            listR = fdgn.R(new String(bArrI, fdfy.b), new char[]{'\n'});
        } catch (IllegalArgumentException e) {
            ((ekrd) ((ekrd) a.j()).g(e).h("com/google/android/libraries/abuse/hades/moirai/download/DefaultBinaryTransparencyVerifier", "verifyProtectionProofHashes", 53, "DefaultBinaryTransparencyVerifier.kt")).q("Invalid log root envelope.");
            dhpjVar = new dhpj(4, 6);
        }
        if (listR.size() != 4) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        if (!fdbq.f(listR.get(0), "DEFAULT")) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        if (!fdbq.f(listR.get(3), "")) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        dhzv dhzvVar = new dhzv(Long.parseLong((String) listR.get(1)), eldz.e.k((CharSequence) listR.get(2)));
        String strJ = eldz.h.j(bArr2);
        if (fdbq.f(strJ, "6e340b9cffb37a989ca544e6bb780a2c78901d3fb33738768511a30617afa01d")) {
            dhpjVar = new dhpj(6, 6);
        } else {
            ekrg ekrgVar = a;
            ((ekrd) ekrgVar.h().h("com/google/android/libraries/abuse/hades/moirai/download/DefaultBinaryTransparencyVerifier", "verifyProtectionProofHashes", 62, "DefaultBinaryTransparencyVerifier.kt")).t("Persephone protection hash: %s", strJ);
            etqo etqoVar = etqyVar2.b;
            if (etqoVar == null) {
                etqoVar = etqo.a;
            }
            long j = dhzvVar.a;
            long j2 = etqoVar.b;
            etqe etqeVar = etqyVar2.d;
            if (etqeVar == null) {
                etqeVar = etqe.a;
            }
            evtg evtgVar = etqeVar.b;
            evtgVar.getClass();
            ArrayList arrayList = new ArrayList(fcva.p(evtgVar, 10));
            Iterator<E> it = evtgVar.iterator();
            while (it.hasNext()) {
                arrayList.add(((evqs) it.next()).I());
            }
            byte[] bArr3 = dhzvVar.b;
            elcu elcuVar = dhzu.a;
            bArr2.getClass();
            if (j2 < 0) {
                throw new IllegalArgumentException("leafIndex " + j2 + " < 0");
            }
            if (j < 0) {
                throw new IllegalArgumentException("treeSize " + j + " < 0");
            }
            if (j2 >= j) {
                throw new IllegalArgumentException("leafIndex is beyond treeSize: " + j2 + " >= " + j);
            }
            int length = bArr2.length;
            elcu elcuVar2 = dhzu.a;
            if (length != elcuVar2.g() / 8) {
                throw new IllegalArgumentException("leafHash has unexpected size " + length + ", want " + (elcuVar2.g() / 8));
            }
            long j3 = j2 ^ (j - 1);
            int i3 = 0;
            while (true) {
                if (i3 >= 64) {
                    i3 = 64;
                    break;
                }
                if ((j3 >>> i3) == 0) {
                    break;
                }
                i3++;
            }
            fcti fctiVar = new fcti(Integer.valueOf(i3), Integer.valueOf(Long.bitCount(j2 >>> i3)));
            int iIntValue = ((Number) fctiVar.a).intValue();
            int iIntValue2 = ((Number) fctiVar.b).intValue();
            int i4 = iIntValue + iIntValue2;
            if (arrayList.size() != i4) {
                throw new IllegalArgumentException("wrong proof size " + arrayList.size() + ", want " + i4);
            }
            byte[] bArrA = bArr2;
            int i5 = 0;
            for (Object obj : fcva.am(arrayList, iIntValue)) {
                int i6 = i5 + 1;
                if (i5 < 0) {
                    fcva.m();
                }
                byte[] bArr4 = (byte[]) obj;
                bArrA = ((j2 >> i5) & 1) == 0 ? dhzu.a(bArrA, bArr4) : dhzu.a(bArr4, bArrA);
                i5 = i6;
            }
            Iterator it2 = fcva.an(arrayList, iIntValue2).iterator();
            while (it2.hasNext()) {
                bArrA = dhzu.a((byte[]) it2.next(), bArrA);
            }
            if (Arrays.equals(bArrA, bArr3)) {
                dhpjVar = new dhpj(0, 7);
            } else {
                ((ekrd) ekrgVar.j().h("com/google/android/libraries/abuse/hades/moirai/download/DefaultBinaryTransparencyVerifier", "verifyProtectionProofHashes", 73, "DefaultBinaryTransparencyVerifier.kt")).q("Inclusion proof is incorrect.");
                dhpjVar = new dhpj(5, bArr2, dhzvVar);
            }
        }
        return dhpjVar.a != 0 ? dhpjVar : new dhpj(0, 7);
    }
}
