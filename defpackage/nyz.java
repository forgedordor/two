/* Decompiled by CFR (replacing failed JADX output) */

/*
 * Decompiled with CFR 0.152.
 */
final class nyz
implements nnd {
    private final mfy a;
    private final mfr b;

    public nyz(mfy mfy2) {
        this.a = mfy2;
        this.b = new mfr();
    }

    /*
     * Enabled aggressive block sorting
     */
    @Override
    public final nnc a(nns nns2, long l) {
        Object object = (nni)nns2;
        long l2 = ((nni)object).a;
        long l3 = ((nni)object).b;
        int n = (int)Math.min(20000L, l2 - l3);
        object = this.b;
        ((mfr)object).G(n);
        nns2.i(((mfr)object).a, 0, n);
        int n2 = -1;
        int n3 = -1;
        l2 = -9223372036854775807L;
        while (true) {
            long l4;
            block11: {
                block14: {
                    block9: {
                        block15: {
                            block13: {
                                block12: {
                                    block10: {
                                        if (((mfr)object).a() < 4) break block9;
                                        if (nza.g(((mfr)object).a, ((mfr)object).b) != 442) {
                                            ((mfr)object).L(1);
                                            continue;
                                        }
                                        ((mfr)object).L(4);
                                        long l5 = nzb.a((mfr)object);
                                        n = n3;
                                        l4 = l2;
                                        if (l5 != -9223372036854775807L) {
                                            l4 = this.a.b(l5);
                                            if (l4 > l) {
                                                if (l2 == -9223372036854775807L) {
                                                    return new nnc(-1, l4, l3);
                                                }
                                                return new nnc(0, -9223372036854775807L, l3 + (long)n3);
                                            }
                                            if (100000L + l4 > l) {
                                                return new nnc(0, -9223372036854775807L, l3 + (long)((mfr)object).b);
                                            }
                                            n = ((mfr)object).b;
                                        }
                                        n3 = ((mfr)object).c;
                                        if (((mfr)object).a() >= 10) break block10;
                                        ((mfr)object).K(n3);
                                        break block11;
                                    }
                                    ((mfr)object).L(9);
                                    n2 = ((mfr)object).j() & 7;
                                    if (((mfr)object).a() >= n2) break block12;
                                    ((mfr)object).K(n3);
                                    break block11;
                                }
                                ((mfr)object).L(n2);
                                if (((mfr)object).a() >= 4) break block13;
                                ((mfr)object).K(n3);
                                break block11;
                            }
                            if (nza.g(((mfr)object).a, ((mfr)object).b) != 443) break block14;
                            ((mfr)object).L(4);
                            n2 = ((mfr)object).n();
                            if (((mfr)object).a() >= n2) break block15;
                            ((mfr)object).K(n3);
                            break block11;
                        }
                        ((mfr)object).L(n2);
                        break block14;
                    }
                    if (l2 != -9223372036854775807L) {
                        return new nnc(-2, l2, l3 + (long)n2);
                    }
                    return nnc.a;
                }
                while (((mfr)object).a() >= 4 && (n2 = nza.g(((mfr)object).a, ((mfr)object).b)) != 442 && n2 != 441 && n2 >>> 8 == 1) {
                    ((mfr)object).L(4);
                    if (((mfr)object).a() < 2) {
                        ((mfr)object).K(n3);
                        break;
                    }
                    n2 = ((mfr)object).n();
                    ((mfr)object).K(Math.min(((mfr)object).c, ((mfr)object).b + n2));
                }
            }
            n2 = ((mfr)object).b;
            n3 = n;
            l2 = l4;
        }
    }

    @Override
    public final void b() {
        this.b.H(mgb.b);
    }
}
