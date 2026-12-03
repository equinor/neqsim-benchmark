# Agent build coordination

Before a build, test, formatter or analyzer that writes this checkout, coordinate
with other sessions and atomically acquire the checkout-root `.agent-build.lock`
directory (`mkdir`, not a check followed by creation). Record the owning host,
PID and task inside it; hold the lock until the entire command and its children
finish, then remove only your own lock. If acquisition fails or an uncoordinated
build is active, wait or agree on another checkout; never remove a lock of
unknown ownership or assume it is stale. Keep locks outside `target`, which
Maven may clean. Separate worktrees are optional unless isolation is explicitly
required; avoid overwriting shared local Maven artifacts by using distinct
candidate versions or separate local repositories.
