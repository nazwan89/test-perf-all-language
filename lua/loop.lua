local start = os.clock()

for i = 1, 100000 do
  -- loop body
end

local elapsed = (os.clock() - start) * 1000000
print(string.format("Lua loop took: %.3f µs", elapsed))