### Why there is no setBalance() and getPin()

The MoMoWallet class does not have a setBalance() method because the balance must not be changed directly from outside the class. All balance changes must happen through methods such as deposit(), withdraw() and transfer(). These methods check the rules before allowing any transaction.

The class also does not have a getPin() method because the PIN is private and confidential. Allowing other classes to access the PIN could expose the user's security information.

### What could go wrong if balance were public?

If the balance were public, other people or classes could change it directly without following the wallet rules. For example, someone could increase their balance without depositing money or reduce another person's balance without authorization.

Making the balance private protects the wallet from unauthorized changes and maintains data security and integrity.
