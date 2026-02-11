package defpackage;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class jsm {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:47:0x0061 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:49:0x0017 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:51:0x0017 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:54:0x005c */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:38:0x006c A[LOOP:0: B:5:0x000d->B:38:0x006c, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x006f A[EDGE_INSN: B:43:0x006f->B:39:0x006f BREAK  A[LOOP:0: B:5:0x000d->B:38:0x006c], SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r0v10, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v12 */
    /* JADX WARN: Type inference failed for: r0v13 */
    /* JADX WARN: Type inference failed for: r0v14 */
    /* JADX WARN: Type inference failed for: r0v15 */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v7, types: [icr] */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r0v9, types: [icr] */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v3, types: [hum] */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v6, types: [hum] */
    /* JADX WARN: Type inference failed for: r2v8 */
    /* JADX WARN: Type inference failed for: r2v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final jfy a(jcr jcrVar) {
        jee jeeVar = jcrVar.v;
        jfy jfyVar = null;
        if ((jeeVar.a() & 8) != 0) {
            icr icrVar = jeeVar.f;
            loop0: while (true) {
                if (icrVar == null) {
                    break;
                }
                if ((icrVar.t & 8) != 0) {
                    jbi jbiVarA = icrVar;
                    ?? humVar = 0;
                    while (jbiVarA != 0) {
                        if (jbiVarA instanceof jfy) {
                            if (jbiVarA.u()) {
                                jfyVar = jbiVarA;
                                break loop0;
                            }
                        } else if ((jbiVarA.t & 8) != 0 && (jbiVarA instanceof jbi)) {
                            icr icrVar2 = jbiVarA.E;
                            int i = 0;
                            jbiVarA = jbiVarA;
                            humVar = humVar;
                            while (icrVar2 != null) {
                                if ((icrVar2.t & 8) != 0) {
                                    i++;
                                    humVar = humVar;
                                    if (i == 1) {
                                        jbiVarA = icrVar2;
                                    } else {
                                        if (humVar == 0) {
                                            humVar = new hum(new icr[16]);
                                        }
                                        if (jbiVarA != 0) {
                                            humVar.n(jbiVarA);
                                        }
                                        humVar.n(icrVar2);
                                        jbiVarA = 0;
                                    }
                                }
                                icrVar2 = icrVar2.w;
                                jbiVarA = jbiVarA;
                                humVar = humVar;
                            }
                            if (i != 1) {
                            }
                        }
                        jbiVarA = jbg.a(humVar);
                    }
                    if ((icrVar.u & 8) != 0) {
                        break;
                    }
                    icrVar = icrVar.w;
                } else if ((icrVar.u & 8) != 0) {
                }
            }
        }
        return jfyVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:45:0x0057 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:48:0x0017 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:50:0x0017 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:53:0x0052 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0062 A[LOOP:0: B:5:0x000d->B:35:0x0062, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0065 A[EDGE_INSN: B:43:0x0065->B:36:0x0065 BREAK  A[LOOP:0: B:5:0x000d->B:35:0x0062], SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r1v10, types: [icr] */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v12, types: [icr] */
    /* JADX WARN: Type inference failed for: r1v13, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v14 */
    /* JADX WARN: Type inference failed for: r1v15 */
    /* JADX WARN: Type inference failed for: r1v16 */
    /* JADX WARN: Type inference failed for: r1v17 */
    /* JADX WARN: Type inference failed for: r1v18 */
    /* JADX WARN: Type inference failed for: r1v9 */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v10 */
    /* JADX WARN: Type inference failed for: r3v11 */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v3, types: [hum] */
    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX WARN: Type inference failed for: r3v5 */
    /* JADX WARN: Type inference failed for: r3v6, types: [hum] */
    /* JADX WARN: Type inference failed for: r3v8 */
    /* JADX WARN: Type inference failed for: r3v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final jsl b(jcr jcrVar, boolean z) {
        jee jeeVar = jcrVar.v;
        jfy jfyVar = null;
        if ((jeeVar.a() & 8) != 0) {
            icr icrVar = jeeVar.f;
            loop0: while (true) {
                if (icrVar == null) {
                    break;
                }
                if ((icrVar.t & 8) != 0) {
                    jbi jbiVarA = icrVar;
                    ?? humVar = 0;
                    while (jbiVarA != 0) {
                        if (jbiVarA instanceof jfy) {
                            jfyVar = jbiVarA;
                            break loop0;
                        }
                        if ((jbiVarA.t & 8) != 0 && (jbiVarA instanceof jbi)) {
                            icr icrVar2 = jbiVarA.E;
                            int i = 0;
                            jbiVarA = jbiVarA;
                            humVar = humVar;
                            while (icrVar2 != null) {
                                if ((icrVar2.t & 8) != 0) {
                                    i++;
                                    humVar = humVar;
                                    if (i == 1) {
                                        jbiVarA = icrVar2;
                                    } else {
                                        if (humVar == 0) {
                                            humVar = new hum(new icr[16]);
                                        }
                                        if (jbiVarA != 0) {
                                            humVar.n(jbiVarA);
                                        }
                                        humVar.n(icrVar2);
                                        jbiVarA = 0;
                                    }
                                }
                                icrVar2 = icrVar2.w;
                                jbiVarA = jbiVarA;
                                humVar = humVar;
                            }
                            if (i != 1) {
                            }
                        }
                        jbiVarA = jbg.a(humVar);
                    }
                    if ((icrVar.u & 8) != 0) {
                        break;
                    }
                    icrVar = icrVar.w;
                } else if ((icrVar.u & 8) != 0) {
                }
            }
        }
        jfyVar.getClass();
        icr icrVarD = jfyVar.D();
        jsc jscVarY = jcrVar.y();
        if (jscVarY == null) {
            jscVarY = new jsc();
        }
        return new jsl(icrVarD, z, jcrVar, jscVarY);
    }
}
