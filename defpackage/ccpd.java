package defpackage;

import com.sun.jna.Memory;
import java.io.IOException;
import java.io.InputStream;
import java.util.Arrays;
import java.util.Iterator;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class ccpd implements cbtg {
    private final ccpe a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ccpd(ccpe ccpeVar) {
        this.a = ccpeVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:17:0x006d */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00d7  */
    /* JADX WARN: Type inference failed for: r1v6, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v7, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v9, types: [eqbu] */
    @Override // defpackage.cbtg
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final InputStream a(InputStream inputStream, cbtf cbtfVar) throws Exception {
        String str;
        ?? A;
        if (!(cbtfVar instanceof cbtd)) {
            Class<?> cls = cbtfVar.getClass();
            int i = fdcj.a;
            throw new IllegalArgumentException("Provided encryption metadata must be MLS, was: ".concat(String.valueOf(new fdbi(cls).c())));
        }
        ccpe ccpeVar = this.a;
        epwc epwcVar = ((cbtd) cbtfVar).a;
        String str2 = epwcVar.c;
        str2.getClass();
        epvy epvyVar = epwcVar.e;
        if (epvyVar == null) {
            epvyVar = epvy.a;
        }
        epvyVar.getClass();
        int i2 = epvyVar.b;
        int iA = epvq.a(i2);
        if (iA == 0 || iA != 3) {
            int iA2 = epvq.a(i2);
            if (iA2 == 0) {
                str = "UNRECOGNIZED";
            } else if (iA2 == 2) {
                str = "ALGORITHM_UNSPECIFIED";
            } else if (iA2 == 3) {
                str = "AES256_CTR_HMAC_SHA256";
            }
            throw new IllegalArgumentException("Unsupported encryption algorithm for Zinnia, was: ".concat(str));
        }
        ccpeVar.a.b();
        try {
            eqbv eqbvVar = eqbu.a;
            byte[] byteArray = epvyVar.toByteArray();
            byte[] bArrCopyOf = Arrays.copyOf(byteArray, byteArray.length);
            bArrCopyOf.getClass();
            fcti fctiVarD = epzk.d(str2);
            Memory memory = (Memory) fctiVarD.a;
            eqau eqauVar = (eqau) fctiVarD.b;
            fcti fctiVarC = epzk.c(bArrCopyOf);
            Memory memory2 = (Memory) fctiVarC.a;
            epzp epzpVarZinnia_ZinniaFileDecryptor_init = eqbu.a.Zinnia_ZinniaFileDecryptor_init(eqauVar, (eqau) fctiVarC.b);
            if (epzpVarZinnia_ZinniaFileDecryptor_init.isOk == 1) {
                A = new eqbu(epzpVarZinnia_ZinniaFileDecryptor_init.union.ok);
                A.c = true;
                if (memory != null) {
                    memory.close();
                }
                if (memory2 != null) {
                    memory2.close();
                }
            } else {
                eqbs eqbsVar = new eqbs(epzpVarZinnia_ZinniaFileDecryptor_init.union.err);
                eqbsVar.b();
                if (memory != null) {
                    memory.close();
                }
                if (memory2 != null) {
                    memory2.close();
                }
                A = fctl.a(eqbsVar);
            }
            fctl.b(A);
            final ccpf ccpfVar = new ccpf((eqbu) A);
            fdev fdevVarJ = fdey.j(fdey.d(new fdae() { // from class: ccox
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdae
                public final Object invoke() throws IOException {
                    byte[] bArr = new byte[102400];
                    int i3 = inputStream.read(bArr, 0, 102400);
                    if (i3 == -1) {
                        return null;
                    }
                    return i3 < 102400 ? fcur.s(bArr, i3) : bArr;
                }
            }), new fdap() { // from class: ccpb
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdap
                public final Object invoke(Object obj) throws Exception {
                    Object objA;
                    byte[] bArr = (byte[]) obj;
                    bArr.getClass();
                    ccpf ccpfVar2 = ccpfVar;
                    if (ccpfVar2.b) {
                        throw new IllegalStateException("Decrypt called after the decryptor was finalized. Create a new decryptor to decrypt\n      another payload or check the control flow to ensure a resource isn't continuing to decrypt\n      after this is finalized.");
                    }
                    try {
                        eqbu eqbuVar = ccpfVar2.a;
                        byte[] bArrCopyOf2 = Arrays.copyOf(bArr, bArr.length);
                        bArrCopyOf2.getClass();
                        fcti fctiVarC2 = epzk.c(bArrCopyOf2);
                        Memory memory3 = (Memory) fctiVarC2.a;
                        epzp epzpVarZinnia_ZinniaFileDecryptor_decrypt_unverified_chunk = eqbu.a.Zinnia_ZinniaFileDecryptor_decrypt_unverified_chunk(eqbuVar.b, (eqau) fctiVarC2.b);
                        if (epzpVarZinnia_ZinniaFileDecryptor_decrypt_unverified_chunk.isOk == 1) {
                            eqam eqamVar = new eqam(epzpVarZinnia_ZinniaFileDecryptor_decrypt_unverified_chunk.union.ok);
                            eqamVar.a();
                            objA = eqamVar;
                            if (memory3 != null) {
                                memory3.close();
                                objA = eqamVar;
                            }
                        } else {
                            eqbs eqbsVar2 = new eqbs(epzpVarZinnia_ZinniaFileDecryptor_decrypt_unverified_chunk.union.err);
                            eqbsVar2.b();
                            if (memory3 != null) {
                                memory3.close();
                            }
                            objA = fctl.a(eqbsVar2);
                        }
                        fctl.b(objA);
                        return ccvs.a((eqam) objA);
                    } catch (Exception e) {
                        throw new Exception("Error decrypting bytes in Zinnia file decryptor.", e);
                    }
                }
            });
            final fdae fdaeVar = new fdae() { // from class: ccpc
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdae
                public final Object invoke() throws Exception {
                    Object objA;
                    ccpf ccpfVar2 = ccpfVar;
                    if (ccpfVar2.b) {
                        throw new IllegalStateException("finalizeAndVerify should only be called once.");
                    }
                    ccpfVar2.b = true;
                    try {
                        epzr epzrVarZinnia_ZinniaFileDecryptor_finalize_and_verify = eqbu.a.Zinnia_ZinniaFileDecryptor_finalize_and_verify(ccpfVar2.a.b);
                        if (epzrVarZinnia_ZinniaFileDecryptor_finalize_and_verify.isOk == 1) {
                            objA = fctx.a;
                        } else {
                            eqbs eqbsVar2 = new eqbs(epzrVarZinnia_ZinniaFileDecryptor_finalize_and_verify.union.err);
                            eqbsVar2.b();
                            objA = fctl.a(eqbsVar2);
                        }
                        fctl.b(objA);
                        return fctx.a;
                    } catch (Exception e) {
                        throw new Exception("Error when finalizing the Zinnia decryptor. Likely causes are that the encryption\n        information is not correct or the entire payload was not processed by this encryptor.", e);
                    }
                }
            };
            final fdft fdftVar = new fdft((fdfu) fdevVarJ);
            return ccpa.a(fdey.d(new fdae() { // from class: ccow
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdae
                public final Object invoke() {
                    Iterator it = fdftVar;
                    if (it.hasNext()) {
                        return it.next();
                    }
                    fdaeVar.invoke();
                    return null;
                }
            }));
        } catch (Exception e) {
            throw new Exception("Error while instantiating the Zinnia FileDecryptor", e);
        }
    }
}
