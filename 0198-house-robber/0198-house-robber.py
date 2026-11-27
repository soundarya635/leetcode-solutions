class Solution(object):
    def recur(self,i,nums):
        if i<0:
            a=[0,0]
            return a
        dp=self.recur(i-1,nums)
        rob=nums[i] + dp[1]
        nrob=max(dp[0],dp[1])
        a=[rob,nrob]
        return a
    def rob(self, nums):
        res=self.recur(len(nums)-1,nums)
        return max(res[0],res[1])
    



        