package defpackage;

import androidx.work.WorkerParameters;
import j$.time.Instant;

/* compiled from: PG */
/* loaded from: classes3.dex */
final class dawj extends fcyz implements fdat {
    Object a;
    int b;
    final /* synthetic */ dawk c;
    final /* synthetic */ WorkerParameters d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dawj(dawk dawkVar, WorkerParameters workerParameters, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.c = dawkVar;
        this.d = workerParameters;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((dawj) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x01a5, code lost:
    
        if (r0.h(r11, r10) != r2) goto L73;
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x01f0, code lost:
    
        if (r11.e(r10) != r2) goto L78;
     */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0054 A[Catch: all -> 0x0034, TryCatch #0 {all -> 0x0034, blocks: (B:4:0x000f, B:78:0x01f3, B:5:0x0014, B:73:0x01a7, B:75:0x01e0, B:8:0x001b, B:65:0x015e, B:67:0x0166, B:69:0x0174, B:71:0x0188, B:74:0x01c5, B:11:0x0022, B:45:0x00e4, B:47:0x00e8, B:49:0x00f3, B:55:0x0102, B:56:0x0107, B:57:0x0108, B:60:0x0129, B:62:0x0147, B:58:0x0118, B:12:0x0027, B:38:0x00b8, B:40:0x00bc, B:42:0x00c7, B:13:0x002c, B:28:0x0084, B:30:0x0088, B:32:0x0093, B:34:0x009d, B:36:0x00a8, B:14:0x0030, B:22:0x004e, B:24:0x0054, B:26:0x0072, B:19:0x003a), top: B:82:0x000c }] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0072 A[Catch: all -> 0x0034, TryCatch #0 {all -> 0x0034, blocks: (B:4:0x000f, B:78:0x01f3, B:5:0x0014, B:73:0x01a7, B:75:0x01e0, B:8:0x001b, B:65:0x015e, B:67:0x0166, B:69:0x0174, B:71:0x0188, B:74:0x01c5, B:11:0x0022, B:45:0x00e4, B:47:0x00e8, B:49:0x00f3, B:55:0x0102, B:56:0x0107, B:57:0x0108, B:60:0x0129, B:62:0x0147, B:58:0x0118, B:12:0x0027, B:38:0x00b8, B:40:0x00bc, B:42:0x00c7, B:13:0x002c, B:28:0x0084, B:30:0x0088, B:32:0x0093, B:34:0x009d, B:36:0x00a8, B:14:0x0030, B:22:0x004e, B:24:0x0054, B:26:0x0072, B:19:0x003a), top: B:82:0x000c }] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0088 A[Catch: all -> 0x0034, TryCatch #0 {all -> 0x0034, blocks: (B:4:0x000f, B:78:0x01f3, B:5:0x0014, B:73:0x01a7, B:75:0x01e0, B:8:0x001b, B:65:0x015e, B:67:0x0166, B:69:0x0174, B:71:0x0188, B:74:0x01c5, B:11:0x0022, B:45:0x00e4, B:47:0x00e8, B:49:0x00f3, B:55:0x0102, B:56:0x0107, B:57:0x0108, B:60:0x0129, B:62:0x0147, B:58:0x0118, B:12:0x0027, B:38:0x00b8, B:40:0x00bc, B:42:0x00c7, B:13:0x002c, B:28:0x0084, B:30:0x0088, B:32:0x0093, B:34:0x009d, B:36:0x00a8, B:14:0x0030, B:22:0x004e, B:24:0x0054, B:26:0x0072, B:19:0x003a), top: B:82:0x000c }] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0093 A[Catch: all -> 0x0034, TryCatch #0 {all -> 0x0034, blocks: (B:4:0x000f, B:78:0x01f3, B:5:0x0014, B:73:0x01a7, B:75:0x01e0, B:8:0x001b, B:65:0x015e, B:67:0x0166, B:69:0x0174, B:71:0x0188, B:74:0x01c5, B:11:0x0022, B:45:0x00e4, B:47:0x00e8, B:49:0x00f3, B:55:0x0102, B:56:0x0107, B:57:0x0108, B:60:0x0129, B:62:0x0147, B:58:0x0118, B:12:0x0027, B:38:0x00b8, B:40:0x00bc, B:42:0x00c7, B:13:0x002c, B:28:0x0084, B:30:0x0088, B:32:0x0093, B:34:0x009d, B:36:0x00a8, B:14:0x0030, B:22:0x004e, B:24:0x0054, B:26:0x0072, B:19:0x003a), top: B:82:0x000c }] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00bc A[Catch: all -> 0x0034, TryCatch #0 {all -> 0x0034, blocks: (B:4:0x000f, B:78:0x01f3, B:5:0x0014, B:73:0x01a7, B:75:0x01e0, B:8:0x001b, B:65:0x015e, B:67:0x0166, B:69:0x0174, B:71:0x0188, B:74:0x01c5, B:11:0x0022, B:45:0x00e4, B:47:0x00e8, B:49:0x00f3, B:55:0x0102, B:56:0x0107, B:57:0x0108, B:60:0x0129, B:62:0x0147, B:58:0x0118, B:12:0x0027, B:38:0x00b8, B:40:0x00bc, B:42:0x00c7, B:13:0x002c, B:28:0x0084, B:30:0x0088, B:32:0x0093, B:34:0x009d, B:36:0x00a8, B:14:0x0030, B:22:0x004e, B:24:0x0054, B:26:0x0072, B:19:0x003a), top: B:82:0x000c }] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00c7 A[Catch: all -> 0x0034, TryCatch #0 {all -> 0x0034, blocks: (B:4:0x000f, B:78:0x01f3, B:5:0x0014, B:73:0x01a7, B:75:0x01e0, B:8:0x001b, B:65:0x015e, B:67:0x0166, B:69:0x0174, B:71:0x0188, B:74:0x01c5, B:11:0x0022, B:45:0x00e4, B:47:0x00e8, B:49:0x00f3, B:55:0x0102, B:56:0x0107, B:57:0x0108, B:60:0x0129, B:62:0x0147, B:58:0x0118, B:12:0x0027, B:38:0x00b8, B:40:0x00bc, B:42:0x00c7, B:13:0x002c, B:28:0x0084, B:30:0x0088, B:32:0x0093, B:34:0x009d, B:36:0x00a8, B:14:0x0030, B:22:0x004e, B:24:0x0054, B:26:0x0072, B:19:0x003a), top: B:82:0x000c }] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00e8 A[Catch: all -> 0x0034, TryCatch #0 {all -> 0x0034, blocks: (B:4:0x000f, B:78:0x01f3, B:5:0x0014, B:73:0x01a7, B:75:0x01e0, B:8:0x001b, B:65:0x015e, B:67:0x0166, B:69:0x0174, B:71:0x0188, B:74:0x01c5, B:11:0x0022, B:45:0x00e4, B:47:0x00e8, B:49:0x00f3, B:55:0x0102, B:56:0x0107, B:57:0x0108, B:60:0x0129, B:62:0x0147, B:58:0x0118, B:12:0x0027, B:38:0x00b8, B:40:0x00bc, B:42:0x00c7, B:13:0x002c, B:28:0x0084, B:30:0x0088, B:32:0x0093, B:34:0x009d, B:36:0x00a8, B:14:0x0030, B:22:0x004e, B:24:0x0054, B:26:0x0072, B:19:0x003a), top: B:82:0x000c }] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00f3 A[Catch: all -> 0x0034, TryCatch #0 {all -> 0x0034, blocks: (B:4:0x000f, B:78:0x01f3, B:5:0x0014, B:73:0x01a7, B:75:0x01e0, B:8:0x001b, B:65:0x015e, B:67:0x0166, B:69:0x0174, B:71:0x0188, B:74:0x01c5, B:11:0x0022, B:45:0x00e4, B:47:0x00e8, B:49:0x00f3, B:55:0x0102, B:56:0x0107, B:57:0x0108, B:60:0x0129, B:62:0x0147, B:58:0x0118, B:12:0x0027, B:38:0x00b8, B:40:0x00bc, B:42:0x00c7, B:13:0x002c, B:28:0x0084, B:30:0x0088, B:32:0x0093, B:34:0x009d, B:36:0x00a8, B:14:0x0030, B:22:0x004e, B:24:0x0054, B:26:0x0072, B:19:0x003a), top: B:82:0x000c }] */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0129 A[Catch: all -> 0x0034, TryCatch #0 {all -> 0x0034, blocks: (B:4:0x000f, B:78:0x01f3, B:5:0x0014, B:73:0x01a7, B:75:0x01e0, B:8:0x001b, B:65:0x015e, B:67:0x0166, B:69:0x0174, B:71:0x0188, B:74:0x01c5, B:11:0x0022, B:45:0x00e4, B:47:0x00e8, B:49:0x00f3, B:55:0x0102, B:56:0x0107, B:57:0x0108, B:60:0x0129, B:62:0x0147, B:58:0x0118, B:12:0x0027, B:38:0x00b8, B:40:0x00bc, B:42:0x00c7, B:13:0x002c, B:28:0x0084, B:30:0x0088, B:32:0x0093, B:34:0x009d, B:36:0x00a8, B:14:0x0030, B:22:0x004e, B:24:0x0054, B:26:0x0072, B:19:0x003a), top: B:82:0x000c }] */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0147 A[Catch: all -> 0x0034, TryCatch #0 {all -> 0x0034, blocks: (B:4:0x000f, B:78:0x01f3, B:5:0x0014, B:73:0x01a7, B:75:0x01e0, B:8:0x001b, B:65:0x015e, B:67:0x0166, B:69:0x0174, B:71:0x0188, B:74:0x01c5, B:11:0x0022, B:45:0x00e4, B:47:0x00e8, B:49:0x00f3, B:55:0x0102, B:56:0x0107, B:57:0x0108, B:60:0x0129, B:62:0x0147, B:58:0x0118, B:12:0x0027, B:38:0x00b8, B:40:0x00bc, B:42:0x00c7, B:13:0x002c, B:28:0x0084, B:30:0x0088, B:32:0x0093, B:34:0x009d, B:36:0x00a8, B:14:0x0030, B:22:0x004e, B:24:0x0054, B:26:0x0072, B:19:0x003a), top: B:82:0x000c }] */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0166 A[Catch: all -> 0x0034, TryCatch #0 {all -> 0x0034, blocks: (B:4:0x000f, B:78:0x01f3, B:5:0x0014, B:73:0x01a7, B:75:0x01e0, B:8:0x001b, B:65:0x015e, B:67:0x0166, B:69:0x0174, B:71:0x0188, B:74:0x01c5, B:11:0x0022, B:45:0x00e4, B:47:0x00e8, B:49:0x00f3, B:55:0x0102, B:56:0x0107, B:57:0x0108, B:60:0x0129, B:62:0x0147, B:58:0x0118, B:12:0x0027, B:38:0x00b8, B:40:0x00bc, B:42:0x00c7, B:13:0x002c, B:28:0x0084, B:30:0x0088, B:32:0x0093, B:34:0x009d, B:36:0x00a8, B:14:0x0030, B:22:0x004e, B:24:0x0054, B:26:0x0072, B:19:0x003a), top: B:82:0x000c }] */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0174 A[Catch: all -> 0x0034, TryCatch #0 {all -> 0x0034, blocks: (B:4:0x000f, B:78:0x01f3, B:5:0x0014, B:73:0x01a7, B:75:0x01e0, B:8:0x001b, B:65:0x015e, B:67:0x0166, B:69:0x0174, B:71:0x0188, B:74:0x01c5, B:11:0x0022, B:45:0x00e4, B:47:0x00e8, B:49:0x00f3, B:55:0x0102, B:56:0x0107, B:57:0x0108, B:60:0x0129, B:62:0x0147, B:58:0x0118, B:12:0x0027, B:38:0x00b8, B:40:0x00bc, B:42:0x00c7, B:13:0x002c, B:28:0x0084, B:30:0x0088, B:32:0x0093, B:34:0x009d, B:36:0x00a8, B:14:0x0030, B:22:0x004e, B:24:0x0054, B:26:0x0072, B:19:0x003a), top: B:82:0x000c }] */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        ctch ctchVar;
        efwo efwoVar;
        String str;
        Object obj2;
        davo davoVar;
        boolean zBooleanValue;
        Object obj3;
        fcyl fcylVar = fcyl.a;
        try {
            switch (this.b) {
                case 0:
                    fctl.b(obj);
                    ctcm ctcmVar = (ctcm) this.c.d.b();
                    this.b = 1;
                    obj = ctcmVar.b(this);
                    if (obj != fcylVar) {
                        ctchVar = (ctch) obj;
                        if (ctchVar == ctch.ACTION_ACCEPT_NOTICE) {
                            dawh.c("Action is " + ctchVar.name() + ". Finishing");
                            return new qam();
                        }
                        ctcm ctcmVar2 = (ctcm) this.c.d.b();
                        this.b = 2;
                        obj = ctcmVar2.a(this);
                        if (obj != fcylVar) {
                            efwoVar = (efwo) obj;
                            if (efwoVar != null) {
                                dawh.c("Accepted account id is not available. Finishing");
                                return new qam();
                            }
                            dawk dawkVar = this.c;
                            if (!fdbq.f(efwoVar, dawkVar.c)) {
                                dawh.c("Accepted account id does not match current account id. Finishing");
                                return new qam();
                            }
                            ctcm ctcmVar3 = (ctcm) dawkVar.d.b();
                            this.b = 3;
                            obj = ctcmVar3.d(this);
                            if (obj != fcylVar) {
                                str = (String) obj;
                                if (str != null) {
                                    dawh.d("Accepted ToS id is missing. Finishing", null);
                                    return new qam();
                                }
                                dawh dawhVar = dawk.a;
                                Object objB = this.c.d.b();
                                objB.getClass();
                                this.a = str;
                                this.b = 4;
                                Object objB2 = dawhVar.b((ctcm) objB, this);
                                if (objB2 != fcylVar) {
                                    obj2 = str;
                                    obj = objB2;
                                    davoVar = (davo) obj;
                                    if (davoVar != null) {
                                        dawh.d("Welcome flow is missing. Finishing", null);
                                        return new qam();
                                    }
                                    dawk dawkVar2 = this.c;
                                    int iOrdinal = davoVar.ordinal();
                                    if (iOrdinal != 0 && iOrdinal != 1) {
                                        if (iOrdinal == 2) {
                                            Object objB3 = dawkVar2.g.b();
                                            objB3.getClass();
                                            zBooleanValue = ((Boolean) objB3).booleanValue();
                                            if (!zBooleanValue) {
                                                davp davpVar = (davp) dawkVar2.e.b();
                                                this.a = obj2;
                                                this.b = 5;
                                                obj = davpVar.a((String) obj2, davoVar, this);
                                                if (obj != fcylVar) {
                                                    obj3 = obj2;
                                                    if (!((Boolean) obj).booleanValue()) {
                                                        dawk dawkVar3 = this.c;
                                                        if (!fdbq.f(obj3, ((dawd) dawkVar3.i.b()).a())) {
                                                            davn davnVar = (davn) dawkVar3.j.b();
                                                            Object objB4 = davnVar.a.b();
                                                            objB4.getClass();
                                                            auvw.k((fdjx) objB4, null, null, new davi(davnVar, null), 3);
                                                            dawh.c("Consent set.");
                                                            dawk dawkVar4 = this.c;
                                                            this.a = null;
                                                            this.b = 7;
                                                            break;
                                                        } else {
                                                            ctcm ctcmVar4 = (ctcm) dawkVar3.d.b();
                                                            Instant instantF = ((cogw) dawkVar3.h.b()).f();
                                                            this.a = null;
                                                            this.b = 6;
                                                            break;
                                                        }
                                                    } else {
                                                        dawh.d("Failed to set consent. Retrying", null);
                                                        return this.c.d(this.d);
                                                    }
                                                }
                                            } else {
                                                dawh.c("Flow " + davoVar.name() + " should not set consent. Finishing");
                                                return new qao();
                                            }
                                        } else if (iOrdinal != 3) {
                                            throw new fctg();
                                        }
                                    }
                                    Object objB5 = dawkVar2.f.b();
                                    objB5.getClass();
                                    zBooleanValue = ((Boolean) objB5).booleanValue();
                                    if (!zBooleanValue) {
                                    }
                                }
                            }
                        }
                    }
                    return fcylVar;
                case 1:
                    fctl.b(obj);
                    ctchVar = (ctch) obj;
                    if (ctchVar == ctch.ACTION_ACCEPT_NOTICE) {
                    }
                    break;
                case 2:
                    fctl.b(obj);
                    efwoVar = (efwo) obj;
                    if (efwoVar != null) {
                    }
                    break;
                case 3:
                    fctl.b(obj);
                    str = (String) obj;
                    if (str != null) {
                    }
                    break;
                case 4:
                    obj2 = this.a;
                    fctl.b(obj);
                    davoVar = (davo) obj;
                    if (davoVar != null) {
                    }
                    break;
                case 5:
                    obj3 = this.a;
                    fctl.b(obj);
                    if (!((Boolean) obj).booleanValue()) {
                    }
                    break;
                case 6:
                    fctl.b(obj);
                    davn davnVar2 = (davn) this.c.j.b();
                    Object objB6 = davnVar2.a.b();
                    objB6.getClass();
                    auvw.k((fdjx) objB6, null, null, new davk(davnVar2, null), 3);
                    dawh.c("Consent set.");
                    dawk dawkVar42 = this.c;
                    this.a = null;
                    this.b = 7;
                    break;
                default:
                    fctl.b(obj);
                    return new qao();
            }
        } catch (Throwable th) {
            dawh.d("Error thrown. Retrying", th);
            return this.c.d(this.d);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new dawj(this.c, this.d, fcxyVar);
    }
}
